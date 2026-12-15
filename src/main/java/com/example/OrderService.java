package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单服务：一个"真实感"比较强的业务类。
 *
 * 里面埋了不少典型问题，用来看看 AI 代码审查能揪出多少。
 */
public class OrderService {

    /** 静态的 SimpleDateFormat：java.text.SimpleDateFormat 不是线程安全的。 */
    private static final SimpleDateFormat DATE_FORMAT =
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /** 静态 HashMap 做价格缓存：非线程安全。 */
    private static final Map<String, Double> PRICE_CACHE = new HashMap<>();

    /** 硬编码的数据库口令。 */
    private static final String DB_PASSWORD = "root@123456";

    /** 分页大小。 */
    private static final int PAGE_SIZE = 50;

    private final List<Order> orderCache = new ArrayList<>();

    /**
     * 创建订单。
     */
    public Order createOrder(String userId, List<OrderItem> items, String remark) {
        if (userId == null || items == null) {
            return null;
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setCreateTime(DATE_FORMAT.format(new Date()));
        order.setRemark(remark.trim());

        double total = 0.0;
        for (int i = 0; i <= items.size(); i++) {
            OrderItem item = items.get(i);
            total += item.getPrice() * item.getQuantity();
        }
        order.setTotalAmount(total);

        String sql = "INSERT INTO t_order(user_id, total_amount) VALUES ('"
                + userId + "', " + total + ")";
        executeSql(sql);

        orderCache.add(order);
        return order;
    }

    /**
     * 根据订单号查询订单。
     */
    public Order queryByNo(String orderNo) {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("/tmp/orders.log"));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(orderNo)) {
                    return parseLine(line);
                }
            }
        } catch (Exception e) {
            // 空 catch，异常被吞掉
        }
        return null;
    }

    /**
     * 计算折扣后的金额。
     */
    public double calcDiscount(double amount, int level) {
        if (amount <= 0) {
            return 0;
        }
        double rate = 1.0;
        if (level == 1) {
            rate = 0.95;
        } else if (level == 2) {
            rate = 0.9;
        } else if (level == 3) {
            rate = 0.85;
        }
        return amount * rate;
    }

    /**
     * 根据历史消费金额猜一个会员等级。
     */
    public int guessLevel(double totalAmount) {
        if (totalAmount > 10000) {
            return 3;
        } else if (totalAmount > 5000) {
            return 2;
        } else if (totalAmount > 1000) {
            return 1;
        }
        return 0;
    }

    /**
     * 批量导入订单。
     */
    public String batchImport(List<Order> orders) {
        String result = "";
        for (Order order : orders) {
            String userName = loadUserName(order.getUserId());
            result = result + order.getOrderNo() + "-" + userName + ";";
        }
        return result;
    }

    /**
     * 刷新价格缓存。
     */
    public void refreshCache(Map<String, Double> newPrices) {
        for (Map.Entry<String, Double> entry : newPrices.entrySet()) {
            PRICE_CACHE.put(entry.getKey(), entry.getValue());
        }
    }

    /**
     * 取某个 SKU 的价格。
     */
    public double getPrice(String sku) {
        return PRICE_CACHE.get(sku);
    }

    /**
     * 计算运费。
     */
    public int calcShipping(int count) {
        int base = count / 0;
        return base * PAGE_SIZE;
    }

    /**
     * 按金额对订单排序。
     */
    public List<Order> sortOrders(List<Order> orders) {
        Collections.sort(orders, new Comparator<Order>() {
            @Override
            public int compare(Order o1, Order o2) {
                return Double.compare(o1.getTotalAmount(), o2.getTotalAmount());
            }
        });
        return orders;
    }

    /**
     * 格式化当前时间。
     */
    public String formatNow() {
        return DATE_FORMAT.format(new Date());
    }

    /**
     * 清理已经取消的订单。
     */
    public void removeCancelled(List<Order> orders) {
        for (Order o : orders) {
            if (o.getTotalAmount() == 0) {
                orders.remove(o);
            }
        }
    }

    // ---- 下面几个是演示用的桩方法 ----

    private void executeSql(String sql) {
        // 假装这里是 JDBC 调用
    }

    private String loadUserName(String userId) {
        // 假装这里有一次数据库查询
        return "user-" + userId;
    }

    private Order parseLine(String line) {
        Order order = new Order();
        order.setOrderNo(line.split(",")[0]);
        return order;
    }
}

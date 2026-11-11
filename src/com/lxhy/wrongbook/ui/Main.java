package com.lxhy.wrongbook.ui;

import com.lxhy.wrongbook.entity.Question;
import com.lxhy.wrongbook.service.QuestionService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        QuestionService service = new QuestionService();
        var book = service.getQuestionBook();

        book.add("高数", "求 y = sinx 的导数", "cosx");
        book.add("英语", "单词 abandon 含义", "放弃");
        book.add("Java", "ArrayList 是否线程安全", "不安全");
        book.add("物理", "重力加速度 g 近似值", "9.8 m/s²");
        book.add("计算机网络", "HTTP 默认端口", "80");

        System.out.println("===== 初始全部错题 =====");
        book.findAll().forEach(System.out::println);

        System.out.println("\n===== 使用 Iterator 删除【英语】 =====");
        book.removeByTag("英语");
        book.findAll().forEach(System.out::println);

        List<Question> batch = new ArrayList<>();
        batch.add(new Question(6, "高数", "极限定义", "略"));
        batch.add(new Question(7, "高数", "洛必达法则", "略"));
        batch.add(new Question(3, "Java", "重复编号，不会导入", "重复"));
        batch.add(new Question(8, "数据库", "主键作用", "唯一标识行"));
        batch.add(new Question(9, "操作系统", "进程和线程区别", "略"));
        batch.add(new Question(6, "高数", "id=6 重复", "重复"));

        System.out.println("\n===== 批量导入前数量：" + book.size() + " =====");
        int added = book.importBatch(batch);
        System.out.println("批量导入后数量：" + book.size());
        System.out.println("本次成功新增：" + added);

        System.out.println("\n===== 导入之后全部错题 =====");
        book.findAll().forEach(System.out::println);

        // ========== 任务五统计输出 ==========
        System.out.println("\n===== 按标签统计错题数量（字典序） =====");
        TreeMap<String, Integer> stat = service.statByTag();
        for (Map.Entry<String, Integer> entry : stat.entrySet()) {
            System.out.println(entry.getKey() + "：" + entry.getValue() + " 道");
        }
    }
}

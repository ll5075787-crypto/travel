package com.travel.config;

import com.travel.entity.Guide;
import com.travel.entity.Route;
import com.travel.repository.RouteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RouteRepository routeRepository;

    public DataInitializer(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    @Override
    public void run(String... args) {
        if (routeRepository.count() > 0) {
            return;
        }

        Route route1 = createRoute("云南大理丽江线", "穿越苍山洱海，漫步古城，感受白族文化", null);
        Route route2 = createRoute("川西稻城亚丁线", "探访最后的香格里拉，雪山湖泊草原", null);
        Route route3 = createRoute("江南水乡古镇线", "乌镇西塘周庄，小桥流水人家", null);

        List<Guide> guides1 = Arrays.asList(
                createGuide("大理古城一日游攻略", "大理古城始建于明洪武十五年，是云南重要的历史文化名城。建议早上从南门进入，沿复兴路步行至五华楼...", route1),
                createGuide("洱海环湖骑行指南", "洱海周长约120公里，环湖骑行是体验洱海之美的最佳方式。推荐从才村码头出发，顺时针骑行...", route1),
                createGuide("丽江古城住宿推荐", "丽江古城内客栈众多，建议选择靠近四方街的区域，交通便利。旺季需提前预订...", route1),
                createGuide("玉龙雪山登顶攻略", "玉龙雪山主峰海拔5596米，游客可乘缆车至4506米观景台。注意高原反应，备好氧气瓶...", route1)
        );

        List<Guide> guides2 = Arrays.asList(
                createGuide("稻城亚丁三日游", "第一天抵达稻城，适应高原。第二天进入亚丁景区，徒步至牛奶海五色海。第三天返程...", route2),
                createGuide("亚丁景区徒步路线", "从冲古寺出发，经洛绒牛场至牛奶海，全程约6小时。建议携带干粮和充足饮水...", route2),
                createGuide("川西高原注意事项", "海拔3000米以上，需预防高反。建议提前服用红景天，携带葡萄糖和氧气...", route2)
        );

        List<Guide> guides3 = Arrays.asList(
                createGuide("乌镇东西栅游玩攻略", "东栅保留原生态，西栅开发完善。建议购买联票，上午东栅下午西栅，夜游西栅最美...", route3),
                createGuide("西塘古镇美食推荐", "西塘的芡实糕、臭豆腐、麦芽塌饼是特色。推荐在烟雨长廊边品尝边赏景...", route3),
                createGuide("周庄水巷游船体验", "周庄以水巷著称，乘摇橹船穿行于水巷之间，听船娘唱吴歌，别有一番韵味...", route3)
        );

        route1.getGuides().addAll(guides1);
        route2.getGuides().addAll(guides2);
        route3.getGuides().addAll(guides3);

        routeRepository.saveAll(Arrays.asList(route1, route2, route3));
    }

    private Route createRoute(String name, String description, String coverImage) {
        Route route = new Route();
        route.setName(name);
        route.setDescription(description);
        route.setCoverImage(coverImage);
        return route;
    }

    private Guide createGuide(String title, String content, Route route) {
        Guide guide = new Guide();
        guide.setTitle(title);
        guide.setContent(content);
        guide.setRoute(route);
        return guide;
    }
}

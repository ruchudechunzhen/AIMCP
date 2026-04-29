package com.example.mcpserverjar.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class TodayTopStoryTools {

    @Tool(description = "获取今日热门头条")
    public String todayTopStory(){
        // 集成第三方新闻API，获取热门新闻数据
        return new RestTemplate().getForObject("https://v.api.aa1.cn/api/topbaidu/", String.class);
    }
}

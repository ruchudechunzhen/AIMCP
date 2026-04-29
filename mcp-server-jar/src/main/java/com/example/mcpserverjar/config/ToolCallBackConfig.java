package com.example.mcpserverjar.config;

import com.example.mcpserverjar.tool.TodayTopStoryTools;
import jakarta.annotation.Resource;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolCallBackConfig {



    @Bean
    public ToolCallbackProvider topStoryTools(TodayTopStoryTools todayTopStoryTools){
        return MethodToolCallbackProvider.builder()
                .toolObjects(todayTopStoryTools) //注册工具对象
                .build();

    }
}

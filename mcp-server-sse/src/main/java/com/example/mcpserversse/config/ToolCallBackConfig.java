package com.example.mcpserversse.config;

import com.example.mcpserversse.tools.VideoSearchTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolCallBackConfig {

    /**
     * 创建视频搜索工具的回调提供者
     */
    @Bean
    public ToolCallbackProvider topStoryTools(VideoSearchTools videoSearchTools){
        return MethodToolCallbackProvider.builder()
                .toolObjects(videoSearchTools)  // 注册工具对象
                .build();
    }
}

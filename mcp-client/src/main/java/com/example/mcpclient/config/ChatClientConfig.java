package com.example.mcpclient.config;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Resource
    private DashScopeChatModel chatModel;

    // ToolCallbackProvider由Spring AI自动配置，包含所有MCP工具
    @Resource
    private ToolCallbackProvider tool;

    @Bean
    public ChatClient chatClient(){
        return ChatClient.builder(chatModel)
                .defaultToolCallbacks(tool)
                .build();
    }

}

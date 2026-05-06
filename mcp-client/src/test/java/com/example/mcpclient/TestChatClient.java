package com.example.mcpclient;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = McpClientApplication.class)
public class TestChatClient {

    @Autowired
    private ChatClient chatClient;

    @Test
    public void testChatClientMCPJar(){
        String content = chatClient.prompt()
                .user("给我一下今天的热点新闻")
                .call()
                .content();

        System.out.println(content);
    }

    @Test
    public void testChatClientMCPSSE(){
        String content = chatClient.prompt()
                .user("请帮我查找一下凡人修仙传这部动漫")
                .call()
                .content();
        System.out.println(content);
    }
    @Test
    public void test03(){

        String url = "https://re.m.jd.com/page/homelike";
        System.out.println(chatClient.prompt()
                .user("使用浏览器打开"+url+"搜索一下电脑,放回给我搜索结果中的第一个")
                .call()
                .content());
    }
}

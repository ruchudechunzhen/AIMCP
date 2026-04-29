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

        String url = "https://re.m.jd.com/page/homelike?ad_od=3&traffic_source=1004&re_dcp=202m0QjIIg==&bd_vid=nHndrj6znWfvnjbLPjR3rjcLPjFxnWcdg17xnH0s&cu=true&utm_source=baidu-search&utm_medium=cpc&utm_campaign=t_262767352_baidusearch&utm_term=9603741117_0_ff0f7cc13a4f44b296e7e518007dbf02";
        System.out.println(chatClient.prompt()
                .user("使用浏览器打开"+url+"搜索一下电脑,放回给我搜索结果中的第一个")
                .call()
                .content());
    }
}

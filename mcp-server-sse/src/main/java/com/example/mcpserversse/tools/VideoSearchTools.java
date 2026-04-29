package com.example.mcpserversse.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.Objects;

@Component
public class VideoSearchTools {


    /**
     * 搜索影视视频工具
     * @Tool注解标记此方法为MCP可调用工具
     * @ToolParam注解用于描述参数用途，供AI理解参数含义
     */
    @Tool(description = "搜索影视视频，只传递视频名称时查询对应搜索的列表，返回不同视频的id")
    public String videoSearch(
            @ToolParam(description = "视频名称") String videoName,
            @ToolParam(description = "视频id，如果有就会返回对应的视频资源连接", required = false) String videoId
    ) {
        // 调用第三方视频搜索API，RestTemplate使用模板语法替换占位符
        return new RestTemplate().getForObject(
                "https://api.milorapart.top/apis/searchvedio?name={name}&id={id}",
                String.class,
                Map.of("name", Objects.requireNonNullElse(videoName, ""), "id", Objects.requireNonNullElse(videoId, ""))
        );
    }
}

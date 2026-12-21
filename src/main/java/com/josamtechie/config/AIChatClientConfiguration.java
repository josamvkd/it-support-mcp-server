package com.josamtechie.config;

import com.josamtechie.tools.ITSupportTicketTool;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AIChatClientConfiguration
{

    @Bean
    public List<ToolCallback> toolCallbacks (ITSupportTicketTool itSupportTicketTool){
        return List.of(ToolCallbacks.from(itSupportTicketTool));
    }
}

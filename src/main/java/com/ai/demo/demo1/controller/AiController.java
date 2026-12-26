package com.ai.demo.demo1.controller;
// package com.ai.demo.demo.controller;

// import org.springframework.ai.chat.client.ChatClient;

// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;

// @RestController
// public class AiController {

// private final ChatClient chatClient;

// // 构造器注入
// public AiController(ChatClient chatClient) {
// this.chatClient = chatClient;
// }

// @GetMapping("/ai/chat")
// public String chat(@RequestParam String message) {
// return chatClient.prompt().user(message).call().content();
// }
// }

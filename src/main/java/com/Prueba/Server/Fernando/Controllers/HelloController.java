package com.Prueba.Server.Fernando.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloController {
  @GetMapping("/")
  public String hello() {
    return "Fernando reverendo gay!";
  }
}


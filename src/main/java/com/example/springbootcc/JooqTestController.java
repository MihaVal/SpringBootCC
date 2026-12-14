package com.example.springbootcc;

import org.jooq.DSLContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JooqTestController {

    private final DSLContext dsl;

    public JooqTestController(DSLContext dsl) {
        this.dsl = dsl;
    }

    @GetMapping("/api/jooq/test")
    public String testConnection() {
        return dsl.fetch("SELECT version()").format();
    }
}

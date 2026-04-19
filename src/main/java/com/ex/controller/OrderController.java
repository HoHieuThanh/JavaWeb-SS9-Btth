package com.ex.controller;

import com.ex.dto.OrderDto;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/order")
@SessionAttributes("order")
public class OrderController {

    @ModelAttribute("order")
    public OrderDto initOrder() {
        return new OrderDto();
    }

    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step2")
    public String step2(@ModelAttribute("order") OrderDto order) {
        return "step2";
    }

    @PostMapping("/step3")
    public String step3(@ModelAttribute("order") OrderDto order) {
        return "step3";
    }

    @PostMapping("/checkout")
    public String checkout(@ModelAttribute("order") OrderDto order,
                           SessionStatus status) {
        System.out.println("Đơn hàng: " + order.getAddress() + " - " + order.getVoucher());
        status.setComplete();
        return "redirect:/success";
    }
}

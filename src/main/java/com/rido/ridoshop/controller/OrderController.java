package com.rido.ridoshop.controller;

import com.rido.ridoshop.domain.Member;
import com.rido.ridoshop.domain.OrderStatus;
import com.rido.ridoshop.domain.item.Item;
import com.rido.ridoshop.service.ItemService;
import com.rido.ridoshop.service.MemberService;
import com.rido.ridoshop.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final MemberService memberService;
    private final ItemService itemService;

    @GetMapping(value = "/order")
    public String createForm(Model model) {
        List<Member> members = memberService.findMembers();
        List<Item> items = itemService.findItems();
        model.addAttribute("members", members);
        model.addAttribute("items", items);
        return "order/orderForm";
    }

    @PostMapping(value = "/order")
    public String order(@RequestParam("memberId") Long memberId,
                        @RequestParam("itemId") Long itemId, @RequestParam("count") int count) {
        orderService.order(memberId, itemId, count);
        return "redirect:/orders";
    }

    @GetMapping(value = "/orders")
    public String orderList(@ModelAttribute("orderSearch") OrderSearch orderSearch, Model model) {

        model.addAttribute("orders", orderService.findOrders(orderSearch));
        model.addAttribute("statuses", OrderStatus.values());
        return "order/orderList";
    }

    @PostMapping(value = "/orders/{orderId}/cancel")
    public String orderCancel(@PathVariable("orderId") Long id) {

        orderService.cancelOrder(id);
        return "redirect:/orders";
    }

}

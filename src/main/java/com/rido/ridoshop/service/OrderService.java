package com.rido.ridoshop.service;

import com.rido.ridoshop.controller.OrderSearch;
import com.rido.ridoshop.domain.*;
import com.rido.ridoshop.domain.item.Item;
import com.rido.ridoshop.repository.ItemRepository;
import com.rido.ridoshop.repository.MemberRepository;
import com.rido.ridoshop.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final MemberRepository memberRepository;
    private final ItemRepository itemRepository;

    //주문
    @Transactional
    public Long order(Long memberId, Long itemId, int count) {
        //엔티티 조회
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalStateException("회원이 존재하지 않습니다."));

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalStateException("상품이 존재하지 않습니다."));

        //배송정보 생성
        Delivery delivery = new Delivery();
        delivery.setAddress(member.getAddress());

        //주문상품 생성
        OrderItem orderItem = OrderItem.createOrderItem(item, item.getPrice(), count);

        //주문생성
        Order order = Order.createOrder(member, delivery, orderItem);

        //주문저장
        orderRepository.save(order);

        return order.getId();
    }

    //취소
    @Transactional
    public void cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("주문이 존재하지 않습니다."));

        order.cancel();
    }


    //검색
    public List<Order> findOrders(OrderSearch orderSearch) {

        return orderRepository.findOrders(orderSearch.getMemberName(), orderSearch.getOrderStatus());
    }
}

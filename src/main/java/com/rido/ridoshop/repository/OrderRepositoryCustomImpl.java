package com.rido.ridoshop.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.rido.ridoshop.domain.*;
import lombok.RequiredArgsConstructor;

import java.util.List;

import static com.rido.ridoshop.domain.QMember.*;
import static com.rido.ridoshop.domain.QOrder.*;
import static com.rido.ridoshop.domain.QOrderItem.*;
import static org.springframework.util.StringUtils.hasText;

@RequiredArgsConstructor
public class OrderRepositoryCustomImpl implements OrderRepositoryCustom{

    private final JPAQueryFactory queryFactory;

    @Override
    public List<Order> findOrders(String name, OrderStatus status) {
        return queryFactory
                .select(order)
                .from(order)
                .leftJoin(order.member, member).fetchJoin()
                .where(
                    nameEq(name),
                    statusEq(status)
                ).fetch();
    }

    private BooleanExpression nameEq(String name) {
        return hasText(name) ? member.name.eq(name) : null;
    }

    private BooleanExpression statusEq(OrderStatus status) {
        return status != null ? order.status.eq(status) : null;
    }

}

package com.example.ecommerce.mapper;

import com.example.ecommerce.dto.OrderDTO;
import com.example.ecommerce.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "user.id", target = "userId")
    OrderDTO toDto(Order order);

    @Mapping(source = "userId", target = "user.id")
    @Mapping(target = "total", ignore = true)
    @Mapping(target = "items", ignore = true)
    Order toEntity(OrderDTO dto);
}


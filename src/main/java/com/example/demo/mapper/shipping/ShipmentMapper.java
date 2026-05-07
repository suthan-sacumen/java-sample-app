package com.example.demo.mapper.shipping;

import com.example.demo.entity.Shipment;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Optional;

/**
 * MyBatis mapper for Shipment persistence operations.
 */
@Mapper
public interface ShipmentMapper {

    @Select("SELECT id, tracking_number, status, origin, destination, created_at, updated_at FROM shipment WHERE id = #{id}")
    @Results(id = "shipmentResultMap", value = {
        @Result(property = "id", column = "id", id = true),
        @Result(property = "trackingNumber", column = "tracking_number"),
        @Result(property = "status", column = "status"),
        @Result(property = "origin", column = "origin"),
        @Result(property = "destination", column = "destination"),
        @Result(property = "createdAt", column = "created_at"),
        @Result(property = "updatedAt", column = "updated_at")
    })
    Optional<Shipment> findById(Long id);

    @Insert("INSERT INTO shipment(tracking_number, status, origin, destination, created_at, updated_at) " +
            "VALUES(#{trackingNumber}, #{status}, #{origin}, #{destination}, #{createdAt}, #{updatedAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(Shipment shipment);

    @Update("UPDATE shipment SET tracking_number = #{trackingNumber}, status = #{status}, " +
            "origin = #{origin}, destination = #{destination}, updated_at = #{updatedAt} WHERE id = #{id}")
    int update(Shipment shipment);

    @Delete("DELETE FROM shipment WHERE id = #{id}")
    int deleteById(Long id);

    @Select("SELECT id, tracking_number, status, origin, destination, created_at, updated_at FROM shipment")
    @ResultMap("shipmentResultMap")
    List<Shipment> findAll();

    @Select("SELECT id, tracking_number, status, origin, destination, created_at, updated_at FROM shipment WHERE tracking_number = #{trackingNumber}")
    @ResultMap("shipmentResultMap")
    Optional<Shipment> findByTrackingNumber(String trackingNumber);
}
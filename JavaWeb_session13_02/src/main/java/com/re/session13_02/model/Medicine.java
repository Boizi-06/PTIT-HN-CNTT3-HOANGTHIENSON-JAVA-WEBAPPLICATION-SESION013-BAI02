package com.re.session13_02.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "medicine")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Medicine {
    // 1. Đánh dấu đây là Khóa chính (Căn cước công dân)
    @Id
    private Long id;

    // Cấu hình chi tiết cho cột tên thuốc (không được để trống)
    @Column(name = "name", nullable = false)
    private String name;

    // Cấu hình chi tiết cho cột đơn vị tính
    @Column(name = "unit")
    private String unit;
}

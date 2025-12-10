package uz.spring.billsplitter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="bills")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // процент за обслуживание, например 10% = 10.00
    @Column(precision = 5, scale = 2)
    private BigDecimal serviceFeePercent;

    // исходная сумма без сервисного сбора
    private BigDecimal price;

    // итоговая сумма = price + serviceFee
    private BigDecimal totalPrice;

    @ManyToOne
    @JoinColumn(name="group_id")
    private Group group;
}

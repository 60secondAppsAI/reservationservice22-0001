package com.reservationservice22.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="inventorys")
@Getter @Setter @NoArgsConstructor
public class Inventory {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="inventory_id")
	private Integer inventoryId;
    
  	@Column(name="item_name")
	private String itemName;
    
  	@Column(name="quantity")
	private int quantity;
    
  	@Column(name="supplier_name")
	private String supplierName;
    

}

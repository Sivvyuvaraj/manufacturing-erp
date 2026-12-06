package com.erp.manufacturing.masterdata.machine;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MachineRepository extends JpaRepository<Machine, Long> {

	boolean existsByMachineCode(String machineCode);
	List<Machine> findByStatus(MachineStatus status);
}

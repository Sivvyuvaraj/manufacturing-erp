package com.erp.manufacturing.masterdata.machine;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MachineRepository extends JpaRepository<Machine, Long> {

	boolean existsByMachineCode(String machineCode);
}

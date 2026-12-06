package com.erp.manufacturing.masterdata.machine;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.manufacturing.exception.DuplicateResourceException;
import com.erp.manufacturing.exception.ResourceNotFoundException;


@Service
public class MachineService {
private final MachineRepository machineRepository;

public MachineService(MachineRepository machineRepository) {
	this.machineRepository = machineRepository;
}

public Machine createMachine(Machine machine) {
	if(machineRepository.existsByMachineCode(machine.getMachineCode())){
		throw new DuplicateResourceException("Machine Code Already Exists : "+ machine.getMachineCode());
	}
	return machineRepository.save(machine);
}
public List<Machine> getAllMachines(){
	return machineRepository.findAll();
}
public List<Machine> getMachinesByStatus(MachineStatus status) {
	return machineRepository.findByStatus(status);
}
public Machine getMachineById(Long id) {
	return machineRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Machine not found with this ID : " + id));
}

public Machine updateMachine(Long id, Machine updatedMachine) {
	Machine existing = getMachineById(id);
	existing.setName(updatedMachine.getName());
	existing.setType(updatedMachine.getType());
	existing.setLocation(updatedMachine.getLocation());
	existing.setCapacityPerHour(updatedMachine.getCapacityPerHour());
	existing.setStatus(updatedMachine.getStatus());
	return machineRepository.save(existing);
}

public void deleteMachine(Long id) {
	Machine existing = getMachineById(id);
	machineRepository.delete(existing);
}

}

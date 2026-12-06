package com.erp.manufacturing.masterdata.machine;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/machines")
public class MachineController {

	private final MachineService machineService;

	public MachineController(MachineService machineService) {
		this.machineService = machineService;
	}

	@PostMapping
	public Machine createMachine(@Valid @RequestBody Machine machine) {
		return machineService.createMachine(machine);
	}

	@GetMapping
	public List<Machine> getAllMachines() {
		return machineService.getAllMachines();
	}

	@GetMapping("/{id}")
	public Machine getMachineById(@PathVariable Long id) {
		return machineService.getMachineById(id);
	}

	@GetMapping(params = "status")
	public List<Machine> getAllMachines(@RequestParam(required = false) MachineStatus status) {
		if (status != null) {
			return machineService.getMachinesByStatus(status);
		}
		return machineService.getAllMachines();
	}

	@PutMapping("/{id}")
	public Machine updateMachine(@PathVariable Long id, @Valid @RequestBody Machine machine) {
		return machineService.updateMachine(id, machine);
	}

	@DeleteMapping("/{id}")
	public void deleteMachine(@PathVariable Long id) {
		machineService.deleteMachine(id);
	}
}
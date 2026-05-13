package com.study.repositories;

import com.study.models.Register;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class RegisterRepository {
    private final Map<Long, Register> registers = new HashMap<>();
    private Long counter = 1L;
    public Optional<Register> findById(Long id) {
        return Optional.ofNullable(registers.get(id));
    }
    public Register save(Register register) {
        if(register.getId() == null) {
            register.setId(counter++);
        }
        registers.put(register.getId(), register);
        return register;
    }
}

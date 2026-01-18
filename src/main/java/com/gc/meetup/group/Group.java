package com.gc.meetup.group;

import java.time.LocalDate;

public record Group(Long id, String name, String description, String orgniser, LocalDate cratedDate) {
    
}

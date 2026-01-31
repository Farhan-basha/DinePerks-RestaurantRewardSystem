package com.dineperks.repository;

import com.dineperks.model.ContactMessage;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ContactMessageRepository
        extends MongoRepository<ContactMessage, String> {
}

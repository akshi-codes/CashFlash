package com.cashflash.service;

import com.cashflash.dto.request.AddContactRequest;
import com.cashflash.dto.request.RemoveTrustedRequest;
import com.cashflash.dto.request.SetTrustedRequest;
import com.cashflash.dto.response.AddContactResponse;
import com.cashflash.dto.response.RemoveTrustedResponse;
import com.cashflash.dto.response.SetTrustedResponse;
import com.cashflash.model.Contact;

import java.util.List;

// Defines contact-management operations for user address books.
public interface ContactService {
    List<Contact> getAllContacts(Long userId);
    AddContactResponse addContact(Long userId, AddContactRequest request);
    SetTrustedResponse setTrusted(Long userId, SetTrustedRequest request);
    RemoveTrustedResponse removeTrusted(Long userId, RemoveTrustedRequest request);
}

package com.todotic.contactlistapi.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.todotic.contactlistapi.dto.ContactFilterDTO;
import com.todotic.contactlistapi.entity.Contact;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Integer> {

    Page<Contact> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String name, String email, Pageable pageable
    );
    
    @Query(
    	    value = """
    	        SELECT DISTINCT c FROM Contact c
    	        LEFT JOIN c.endereco e
    	        WHERE (:#{#filter.name} IS NULL
    	            OR LOWER(c.name) LIKE LOWER(CONCAT('%', :#{#filter.name}, '%')))
    	          AND (:#{#filter.email} IS NULL
    	            OR LOWER(c.email) LIKE LOWER(CONCAT('%', :#{#filter.email}, '%')))
    	          AND (:#{#filter.uf} IS NULL
    	            OR UPPER(e.uf) = UPPER(:#{#filter.uf}))
    	          AND (:#{#filter.localidade} IS NULL
    	            OR LOWER(e.localidade) LIKE LOWER(CONCAT('%', :#{#filter.localidade}, '%')))
    	        """,
    	    countQuery = """
    	        SELECT COUNT(DISTINCT c.id) FROM Contact c
    	        LEFT JOIN c.endereco e
    	        WHERE (:#{#filter.name} IS NULL
    	            OR LOWER(c.name) LIKE LOWER(CONCAT('%', :#{#filter.name}, '%')))
    	          AND (:#{#filter.email} IS NULL
    	            OR LOWER(c.email) LIKE LOWER(CONCAT('%', :#{#filter.email}, '%')))
    	          AND (:#{#filter.uf} IS NULL
    	            OR UPPER(e.uf) = UPPER(:#{#filter.uf}))
    	          AND (:#{#filter.localidade} IS NULL
    	            OR LOWER(e.localidade) LIKE LOWER(CONCAT('%', :#{#filter.localidade}, '%')))
    	        """
    	)
    	Page<Contact> searchContacts(@Param("filter") ContactFilterDTO filter, Pageable pageable);
    
}
package com.sitesurvey.usermodule.repository;

import com.sitesurvey.usermodule.model.entity.Memberships;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MembershipsRepository extends JpaRepository<Memberships, Long> {
    Optional<Memberships> findFirstByUserId(Long userId);
}
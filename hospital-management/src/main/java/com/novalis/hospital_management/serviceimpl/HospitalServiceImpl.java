package com.novalis.hospital_management.serviceimpl;

import com.novalis.hospital_management.entity.Hospital;
import com.novalis.hospital_management.exception.DuplicateHospitalCodeException;
import com.novalis.hospital_management.exception.DuplicateHospitalEmailException;
import com.novalis.hospital_management.exception.DuplicateHospitalPhoneException;
import com.novalis.hospital_management.exception.HospitalNotFoundException;
import com.novalis.hospital_management.repository.HospitalRepository;
import com.novalis.hospital_management.services.HospitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.List;
@Service
@RequiredArgsConstructor
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepository repository;

    @Override
    public Hospital saveHospital(Hospital hospital) {

        if(repository.existsByHospitalCode(hospital.getHospitalCode())){
            throw new DuplicateHospitalCodeException(hospital.getHospitalCode());
        }

        if(repository.existsByEmail(hospital.getEmail())){
            throw new DuplicateHospitalEmailException(hospital.getEmail());
        }

        if(repository.existsByPhoneNumber(hospital.getPhoneNumber())){
            throw new DuplicateHospitalPhoneException(hospital.getPhoneNumber());
        }

        return repository.save(hospital);
    }
    @Override
    public List<Hospital> getAllHospitals() {
        return repository.findAll();
    }


    @Override
    public Hospital getHospitalById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new HospitalNotFoundException(id));
    }
    @Override
    public Hospital updateHospital(Long id, Hospital hospital) {

        Hospital h = repository.findById(id)
                .orElseThrow(() -> new HospitalNotFoundException(id));

        h.setHospitalName(hospital.getHospitalName());
        h.setHospitalCode(hospital.getHospitalCode());
        h.setAddress(hospital.getAddress());
        h.setCity(hospital.getCity());
        h.setState(hospital.getState());
        h.setCountry(hospital.getCountry());
        h.setPhoneNumber(hospital.getPhoneNumber());
        h.setEmail(hospital.getEmail());
        h.setStatus(hospital.getStatus());

        return repository.save(h);
    }

    @Override
    public void deleteHospital(Long id) {

        Hospital hospital = repository.findById(id)
                .orElseThrow(() -> new HospitalNotFoundException(id));

        repository.delete(hospital);
    }
    @Override
    public Page<Hospital> getHospitals(
            int page,
            int size,
            String sortBy,
            String search) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy));

        if (search != null && !search.isBlank()) {

            return repository.findByHospitalNameContainingIgnoreCase(
                    search,
                    pageable);
        }

        return repository.findAll(pageable);
    }
}
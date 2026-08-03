package com.easyride.app.service;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.easyride.app.dto.VehicleDTO;
import com.easyride.app.dto.mapper.VehicleMapper;
import com.easyride.app.entity.Vehicle;
import com.easyride.app.entity.VehicleCategory;
import com.easyride.app.entity.VehicleImage;
import com.easyride.app.exception.ResourceNotFoundException;
import com.easyride.app.repository.VehicleCategoryRepository;
import com.easyride.app.repository.VehicleImageRepository;
import com.easyride.app.repository.VehicleRepository;

@Service
public class VehicleService implements IVehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private VehicleCategoryRepository categoryRepo;

    @Autowired
    private VehicleImageRepository imageRepository;

    private final String UPLOAD_DIR = "uploads/";

    @Override
    public VehicleDTO saveVehicle(VehicleDTO vehicleDto, MultipartFile[] images) throws IOException {

        VehicleCategory category = categoryRepo.findById(vehicleDto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category Not Found"));

        Vehicle vehicle = VehicleMapper.toEntity(vehicleDto, category);

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        if (images != null && images.length > 0) {

            Files.createDirectories(Paths.get(UPLOAD_DIR));

            List<VehicleImage> imageList = new ArrayList<>();

            for (MultipartFile file : images) {

                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

                Path path = Paths.get(UPLOAD_DIR, fileName);

                Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

                VehicleImage image = new VehicleImage();
                image.setImageName(file.getOriginalFilename());
                image.setImageType(file.getContentType());
                image.setImagePath(fileName);
                image.setVehicle(savedVehicle);

                imageList.add(image);
            }

            imageRepository.saveAll(imageList);

            savedVehicle.setImages(imageList);
        }

        return VehicleMapper.toDTO(savedVehicle);
    }

    @Override
    public List<VehicleDTO> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(VehicleMapper::toDTO)
                .toList();
    }

    @Override
    public VehicleDTO getVehicleById(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle Not Found"));

        return VehicleMapper.toDTO(vehicle);
    }

    @Override
    public void deleteVehicle(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle Not Found"));

        vehicleRepository.delete(vehicle);
    }

    @Override
    public VehicleDTO updateVehicle(Long id, VehicleDTO vehicleDto) {

        Vehicle existingVehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle Not Found"));

        VehicleCategory category = categoryRepo.findById(vehicleDto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category Not Found"));

        existingVehicle.setVehicleName(vehicleDto.getVehicleName());
        existingVehicle.setBrand(vehicleDto.getBrand());
        existingVehicle.setModel(vehicleDto.getModel());
        existingVehicle.setVehicleNumber(vehicleDto.getVehicleNumber());
        existingVehicle.setRentPerDay(vehicleDto.getRentPerDay());
        existingVehicle.setStatus(vehicleDto.getStatus());
        existingVehicle.setCategory(category);

        Vehicle updatedVehicle = vehicleRepository.save(existingVehicle);

        return VehicleMapper.toDTO(updatedVehicle);
    }




}
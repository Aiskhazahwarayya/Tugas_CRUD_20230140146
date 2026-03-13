package com.example.praktikum2.service.lmpl;

import com.example.praktikum2.mapper.KtpMapper;
import com.example.praktikum2.model.dto.KtpAddRequest;
import com.example.praktikum2.model.dto.KtpDto;
import com.example.praktikum2.model.entry.Ktp;
import com.example.praktikum2.repository.KtpRepository;
import com.example.praktikum2.service.KtpService;
import com.example.praktikum2.util.ValidationUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class KtpServicelmpl implements KtpService {

    @Autowired
    private KtpRepository ktpRepository;

    @Autowired
    private ValidationUtil validationUtil;

    @Override
    public KtpDto AddKtp(KtpAddRequest request) {
        validationUtil.validate(request);

        // Tambahan fitur sesuai tugas: Cek jika nomor KTP sudah ada
        if (ktpRepository.existsByNomorKtp(request.getNomorKtp())) {
            throw new RuntimeException("Nomor KTP sudah terdaftar!");
        }

        // Tidak pakai UUID karena ID KTP itu Auto Increment (Integer)
        Ktp saveKtp = Ktp.builder()
                .nomorKtp(request.getNomorKtp())
                .namaLengkap(request.getNamaLengkap())
                .alamat(request.getAlamat())
                .tanggalLahir(request.getTanggalLahir())
                .jenisKelamin(request.getJenisKelamin())
                .build();

        ktpRepository.save(saveKtp);

        KtpDto ktpDto = KtpMapper.MAPPER.toKtpDtoData(saveKtp);
        return ktpDto;
    }

    @Override
    public List<KtpDto> getAllKtp() {
        List<Ktp> ktps = ktpRepository.findAll();
        List<KtpDto> ktpDto = new ArrayList<>();
        for (Ktp ktp : ktps){
            ktpDto.add(KtpMapper.MAPPER.toKtpDtoData(ktp));
        }
        return ktpDto;
    }

    @Override
    public KtpDto getKtpById(Integer id) {
        Ktp ktp = ktpRepository.findById(id).orElseThrow(() -> new RuntimeException("KTP not found"));
        return KtpMapper.MAPPER.toKtpDtoData(ktp);
    }

    @Override
    public KtpDto UpdateKtp(Integer id, KtpAddRequest request) {
        validationUtil.validate(request);

        Ktp existingKtp = ktpRepository.findById(id).orElseThrow(() -> new RuntimeException("KTP not found"));

        // Tambahan fitur sesuai tugas: Cek duplikat saat update nomor KTP
        if (!existingKtp.getNomorKtp().equals(request.getNomorKtp()) && ktpRepository.existsByNomorKtp(request.getNomorKtp())) {
            throw new RuntimeException("Nomor KTP sudah terdaftar!");
        }

        Ktp ktp = Ktp.builder()
                .id(existingKtp.getId())
                .nomorKtp(request.getNomorKtp())
                .namaLengkap(request.getNamaLengkap())
                .alamat(request.getAlamat())
                .tanggalLahir(request.getTanggalLahir())
                .jenisKelamin(request.getJenisKelamin())
                .build();
        ktpRepository.save(ktp);

        return KtpMapper.MAPPER.toKtpDtoData(ktp);
    }

    @Override
    public void DeleteKtp(Integer id) {
        Ktp ktp = ktpRepository.findById(id).orElseThrow(()-> new RuntimeException("KTP not found"));
        ktpRepository.delete(ktp);
    }
}


package org.example.md03_session09_homework.services;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.md03_session09_homework.dtos.req.CandidateApplyDTO;
import org.example.md03_session09_homework.exceptions.InvalidFileException;
import org.example.md03_session09_homework.models.Candidate;
import org.example.md03_session09_homework.repositories.ICandidateRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CandidateService {
    private final ICandidateRepository candidateRepository;
    private final Cloudinary cloudinary;

    @Transactional
    public Candidate applyJob(CandidateApplyDTO dto) {
        Candidate candidate = new Candidate();
        candidate.setName(dto.getName());
        candidate.setEmail(dto.getEmail());
        candidateRepository.save(candidate);

        MultipartFile file = dto.getCvFile();
        if (file == null || file.isEmpty()) {
            throw new InvalidFileException("File CV không được để trống");
        }
        String originalFileName = file.getOriginalFilename();
        if (originalFileName == null || !originalFileName.endsWith(".pdf")) {
            throw new InvalidFileException("File CV phải có định dạng PDF");
        }

        // Giả lập lỗi để test Rollback
        // Nếu truyền email là "error@gmail.com", hệ thống sẽ cố tình văng lỗi ở bước này.
        // Bạn sẽ thấy trong Database: Ứng viên này KHÔNG HỀ ĐƯỢC LƯU dù hàm save() ở dòng 22 đã chạy!
        if ("error@gmail.com".equals(dto.getEmail())) {
            throw new RuntimeException("Giả lập lỗi kết nối máy chủ khi upload file CV!");
        }

        String cvUrl = "";
        try {
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap("folder", "candidate_cvs", "resource_type", "auto"));
            cvUrl = uploadResult.get("secure_url").toString();
        } catch (IOException ex) {
            throw new RuntimeException("Lỗi kết nối với Cloudinary khi upload file CV.", ex);
        }
        candidate.setCvUrl(cvUrl);
        return candidateRepository.save(candidate);
    }
}

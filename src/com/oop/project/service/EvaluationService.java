package service;
import model.Applicant;

public class EvaluationService {

    /**
     * FR-3.1 & FR-3.2: Tính điểm và Phân loại ứng viên
     */
    public void evaluateApplicant(Applicant applicant, double score) {
        
        // 1. Gán điểm số cho ứng viên (FR-3.1)
        applicant.setEvaluationScore(score);

        // 2. Phân loại dựa trên bộ luật HR (FR-3.2) - Thang điểm 10
        if (score >= 8.0) {
            applicant.setStatus("Approved");         // trên 8.0 thì duyệt
        } else if (score >= 5.0) {
            applicant.setStatus("Review Required");  // cần xem xét thêm
        } else {
            applicant.setStatus("Rejected");         // loại
        }
    }
}

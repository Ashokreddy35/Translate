package TranslateConvertData.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import TranslateConvertData.model.PdfFileEntity;
import TranslateConvertData.repository.PdfStorageRepository;
import TranslateConvertData.util.TranslationUtil;

@Service
public class TranslationService {

    @Autowired
    private TranslationUtil translationUtil;

    @Autowired
    private PdfStorageRepository pdfStorageRepository;

    public byte[] processAndTranslatePdf1(MultipartFile file) {
        String extractedText = translationUtil.extractTextFromPdf(file);
        String translatedText = translationUtil.translateTextToTelugu(extractedText);
        byte[] teluguPdf = translationUtil.generateTeluguPdf(translatedText);

        // Optional: Save to DB
        PdfFileEntity pdfFile = new PdfFileEntity();
        pdfFile.setFileData(teluguPdf);
        pdfFile.setFileName("translated_telugu.pdf");
        pdfStorageRepository.save(pdfFile);

        return teluguPdf;
    }

	public byte[] processAndTranslatePdf(MultipartFile file) {
		// TODO Auto-generated method stub
		return null;
	}
}
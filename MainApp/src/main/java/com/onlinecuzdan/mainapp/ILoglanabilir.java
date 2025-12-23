package com.onlinecuzdan.mainapp;

public interface ILoglanabilir {
    String logMetniOlustur();
    void logKaydet(); // Log'u dosyaya kaydet
    String getLogTuru(); // Log türünü döndür (TRANSFER, FATURA vb.)
}
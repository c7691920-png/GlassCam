package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class m20 {
    public static final String[] a = {"en", "id", "ms", "es", "pt", "fr", "de", "it", "tr", "vi", "ja", "zh", "ko"};
    public static final HashMap b = new HashMap();
    public static final HashMap c = new HashMap();
    public static final HashSet d = new HashSet();

    static {
        d("Belum ada foto atau video", "No photos or videos yet", "Belum ada foto atau video", "Belum ada foto atau video", "Aún no hay fotos ni vídeos", "Ainda não há fotos ou vídeos", "Aucune photo ni vidéo", "Noch keine Fotos oder Videos", "Ancora nessuna foto o video", "Henüz fotoğraf veya video yok", "Chưa có ảnh hoặc video", "写真やビデオはまだありません", "还没有照片或视频", "아직 사진이나 동영상이 없습니다");
        d("Foto, Live Photo, dan Video SmoothCam akan muncul di sini.", "SmoothCam photos, Motion Photos and videos will appear here.", "Foto, Foto Gerak, dan Video SmoothCam akan muncul di sini.", "Foto, Foto Gerakan dan video SmoothCam akan dipaparkan di sini.", "Las fotos, fotos con movimiento y vídeos de SmoothCam aparecerán aquí.", "As fotos, fotos em movimento e vídeos do SmoothCam aparecerão aqui.", "Les photos, photos animées et vidéos SmoothCam apparaîtront ici.", "SmoothCam-Fotos, Bewegungsfotos und Videos erscheinen hier.", "Le foto, foto in movimento e i video di SmoothCam appariranno qui.", "SmoothCam fotoğrafları, Hareketli Fotoğraflar ve videolar burada görünecek.", "Ảnh, Ảnh chuyển động và video SmoothCam sẽ xuất hiện ở đây.", "SmoothCamの写真、モーションフォト、ビデオがここに表示されます。", "SmoothCam 的照片、动态照片和视频将显示在这里。", "SmoothCam 사진, 모션 포토, 동영상이 여기에 표시됩니다.");
        d("Today", "Today", "Hari ini", "Hari ini", "Hoy", "Hoje", "Aujourd’hui", "Heute", "Oggi", "Bugün", "Hôm nay", "今日", "今天", "오늘");
        d("Yesterday", "Yesterday", "Kemarin", "Semalam", "Ayer", "Ontem", "Hier", "Gestern", "Ieri", "Dün", "Hôm qua", "昨日", "昨天", "어제");
        d("Library", "Library", "Pustaka", "Pustaka", "Biblioteca", "Biblioteca", "Photothèque", "Mediathek", "Libreria", "Kitaplık", "Thư viện", "ライブラリ", "图库", "보관함");
        d("Collections", "Collections", "Koleksi", "Koleksi", "Colecciones", "Coleções", "Collections", "Sammlungen", "Raccolte", "Koleksiyonlar", "Bộ sưu tập", "コレクション", "精选集", "컬렉션");
        d("Select", "Select", "Pilih", "Pilih", "Seleccionar", "Selecionar", "Sélectionner", "Auswählen", "Seleziona", "Seç", "Chọn", "選択", "选择", "선택");
        d("Cancel", "Cancel", "Batal", "Batal", "Cancelar", "Cancelar", "Annuler", "Abbrechen", "Annulla", "İptal", "Hủy", "キャンセル", "取消", "취소");
        d("Batal", "Cancel", "Batal", "Batal", "Cancelar", "Cancelar", "Annuler", "Abbrechen", "Annulla", "İptal", "Hủy", "キャンセル", "取消", "취소");
        d("Hapus", "Delete", "Hapus", "Padam", "Eliminar", "Excluir", "Supprimer", "Löschen", "Elimina", "Sil", "Xóa", "削除", "删除", "삭제");
        d("Select Items", "Select Items", "Pilih Item", "Pilih Item", "Seleccionar elementos", "Selecionar itens", "Sélectionner des éléments", "Objekte auswählen", "Seleziona elementi", "Öğe Seç", "Chọn mục", "項目を選択", "选择项目", "항목 선택");
        d("Years", "Years", "Tahun", "Tahun", "Años", "Anos", "Années", "Jahre", "Anni", "Yıllar", "Năm", "年", "年", "연도");
        d("Months", "Months", "Bulan", "Bulan", "Meses", "Meses", "Mois", "Monate", "Mesi", "Aylar", "Tháng", "月", "月", "월");
        d("All", "All", "Semua", "Semua", "Todo", "Tudo", "Tout", "Alle", "Tutto", "Tümü", "Tất cả", "すべて", "全部", "전체");
        d("Search", "Search", "Cari", "Cari", "Buscar", "Pesquisar", "Rechercher", "Suchen", "Cerca", "Ara", "Tìm kiếm", "検索", "搜索", "검색");
        d("Recents", "Recents", "Terbaru", "Terkini", "Recientes", "Recentes", "Récents", "Zuletzt", "Recenti", "Son Kullanılanlar", "Gần đây", "最近", "最近", "최근");
        d("Search your library...", "Search your library...", "Cari di pustaka Anda...", "Cari dalam pustaka anda...", "Busca en tu biblioteca...", "Pesquise na sua biblioteca...", "Rechercher dans votre photothèque...", "Mediathek durchsuchen...", "Cerca nella libreria...", "Kitaplığında ara...", "Tìm trong thư viện...", "ライブラリを検索...", "搜索图库…", "보관함 검색...");
        d("Add a Caption", "Add a Caption", "Tambahkan Keterangan", "Tambah Kapsyen", "Añadir un pie de foto", "Adicionar legenda", "Ajouter une légende", "Beschriftung hinzufügen", "Aggiungi una didascalia", "Başlık Ekle", "Thêm chú thích", "キャプションを追加", "添加说明", "설명 추가");
        d("Adjust", "Adjust", "Sesuaikan", "Laras", "Ajustar", "Ajustar", "Ajuster", "Anpassen", "Regola", "Ayarla", "Điều chỉnh", "調整", "调整", "조정");
        d("Adjust Date & Time", "Adjust Date & Time", "Sesuaikan Tanggal & Waktu", "Laras Tarikh & Masa", "Ajustar fecha y hora", "Ajustar data e hora", "Ajuster la date et l’heure", "Datum & Uhrzeit anpassen", "Regola data e ora", "Tarih ve Saati Ayarla", "Điều chỉnh ngày & giờ", "日付と時刻を調整", "调整日期与时间", "날짜 및 시간 조정");
        d("Original", "Original", "Asli", "Asal", "Original", "Original", "Original", "Original", "Originale", "Orijinal", "Gốc", "オリジナル", "原始", "원본");
        d("Adjusted", "Adjusted", "Disesuaikan", "Dilaraskan", "Ajustado", "Ajustado", "Ajusté", "Angepasst", "Regolato", "Ayarlandı", "Đã điều chỉnh", "調整後", "已调整", "조정됨");
        d("Time", "Time", "Waktu", "Masa", "Hora", "Hora", "Heure", "Uhrzeit", "Ora", "Saat", "Giờ", "時刻", "时间", "시간");
        d("Time Zone", "Time Zone", "Zona Waktu", "Zon Masa", "Zona horaria", "Fuso horário", "Fuseau horaire", "Zeitzone", "Fuso orario", "Saat Dilimi", "Múi giờ", "タイムゾーン", "时区", "시간대");
        d("Captured Location", "Captured Location", "Lokasi Pengambilan", "Lokasi Dirakam", "Ubicación de captura", "Local da captura", "Lieu de capture", "Aufnahmeort", "Luogo di scatto", "Çekim Konumu", "Vị trí chụp", "撮影場所", "拍摄位置", "촬영 위치");
        d("Add To", "Add To", "Tambahkan ke", "Tambah ke", "Añadir a", "Adicionar a", "Ajouter à", "Hinzufügen zu", "Aggiungi a", "Ekle", "Thêm vào", "追加先", "添加到", "추가");
        d("Adjust Info", "Adjust Info", "Sesuaikan Info", "Laras Maklumat", "Ajustar información", "Ajustar informações", "Ajuster les infos", "Info anpassen", "Regola info", "Bilgiyi Ayarla", "Điều chỉnh thông tin", "情報を調整", "调整信息", "정보 조정");
        d("Copy", "Copy", "Salin", "Salin", "Copiar", "Copiar", "Copier", "Kopieren", "Copia", "Kopyala", "Sao chép", "コピー", "拷贝", "복사");
        d("Duplicate", "Duplicate", "Duplikat", "Duplikasi", "Duplicar", "Duplicar", "Dupliquer", "Duplizieren", "Duplica", "Çoğalt", "Nhân bản", "複製", "复制", "복제");
        d("Hide", "Hide", "Sembunyikan", "Sembunyi", "Ocultar", "Ocultar", "Masquer", "Ausblenden", "Nascondi", "Gizle", "Ẩn", "非表示", "隐藏", "가리기");
        d("Start Slideshow", "Start Slideshow", "Mulai Slideshow", "Mula Tayangan Slaid", "Iniciar presentación", "Iniciar apresentação", "Lancer le diaporama", "Diashow starten", "Avvia presentazione", "Slayt Gösterisini Başlat", "Bắt đầu trình chiếu", "スライドショーを開始", "开始幻灯片放映", "슬라이드쇼 시작");
        d("Stop Slideshow", "Stop Slideshow", "Hentikan Slideshow", "Henti Tayangan Slaid", "Detener presentación", "Parar apresentação", "Arrêter le diaporama", "Diashow beenden", "Interrompi presentazione", "Slayt Gösterisini Durdur", "Dừng trình chiếu", "スライドショーを停止", "停止幻灯片放映", "슬라이드쇼 중지");
        d("Memories", "Memories", "Kenangan", "Kenangan", "Recuerdos", "Memórias", "Souvenirs", "Rückblicke", "Ricordi", "Anılar", "Kỷ niệm", "メモリー", "回忆", "추억");
        d("Pinned", "Pinned", "Disematkan", "Disematkan", "Fijados", "Fixados", "Épinglés", "Angeheftet", "Fissati", "Sabitlenenler", "Đã ghim", "ピン留め", "已固定", "고정됨");
        d("Albums", "Albums", "Album", "Album", "Álbumes", "Álbuns", "Albums", "Alben", "Album", "Albümler", "Album", "アルバム", "相簿", "앨범");
        d("Album", "Album", "Album", "Album", "Álbum", "Álbum", "Album", "Album", "Album", "Albüm", "Album", "アルバム", "相簿", "앨범");
        d("Recent Highlights", "Recent Highlights", "Sorotan Terbaru", "Sorotan Terkini", "Destacados recientes", "Destaques recentes", "Moments forts récents", "Neueste Highlights", "Highlight recenti", "Son Öne Çıkanlar", "Nổi bật gần đây", "最近のハイライト", "近期精选", "최근 하이라이트");
        d("Recently Saved", "Recently Saved", "Baru Disimpan", "Baru Disimpan", "Guardado recientemente", "Salvo recentemente", "Enregistré récemment", "Kürzlich gesichert", "Salvati di recente", "Son Kaydedilenler", "Đã lưu gần đây", "最近保存", "最近保存", "최근 저장됨");
        d("Recently Viewed", "Recently Viewed", "Baru Dilihat", "Baru Dilihat", "Visto recientemente", "Visto recentemente", "Vu récemment", "Zuletzt angesehen", "Visti di recente", "Son Görüntülenenler", "Đã xem gần đây", "最近表示", "最近查看", "최근 본 항목");
        d("Favorites", "Favorites", "Favorit", "Kegemaran", "Favoritos", "Favoritos", "Favoris", "Favoriten", "Preferiti", "Favoriler", "Yêu thích", "お気に入り", "个人收藏", "즐겨찾기");
        d("Favourites", "Favourites", "Favorit", "Kegemaran", "Favoritos", "Favoritos", "Favoris", "Favoriten", "Preferiti", "Favoriler", "Yêu thích", "お気に入り", "个人收藏", "즐겨찾기");
        d("Videos", "Videos", "Video", "Video", "Vídeos", "Vídeos", "Vidéos", "Videos", "Video", "Videolar", "Video", "ビデオ", "视频", "비디오");
        d("Photos", "Photos", "Foto", "Foto", "Fotos", "Fotos", "Photos", "Fotos", "Foto", "Fotoğraflar", "Ảnh", "写真", "照片", "사진");
        d("Foto", "Photos", "Foto", "Foto", "Fotos", "Fotos", "Photos", "Fotos", "Foto", "Fotoğraflar", "Ảnh", "写真", "照片", "사진");
        d("Live Photos", "Motion Photos", "Foto Gerak", "Foto Gerakan", "Fotos con movimiento", "Fotos em movimento", "Photos animées", "Bewegungsfotos", "Foto in movimento", "Hareketli Fotoğraflar", "Ảnh chuyển động", "モーションフォト", "动态照片", "모션 포토");
        d("Slow-Motion", "Slow-Motion", "Gerak Lambat", "Gerak Perlahan", "Cámara lenta", "Câmera lenta", "Ralenti", "Zeitlupe", "Slow motion", "Ağır Çekim", "Quay chậm", "スロー", "慢动作", "슬로 모션");
        d("Cinema & Motion", "Cinema & Motion", "Sinema & Gerak", "Sinema & Gerakan", "Cine y movimiento", "Cinema e movimento", "Cinéma et mouvement", "Kino & Bewegung", "Cinema e movimento", "Sinema ve Hareket", "Điện ảnh & chuyển động", "シネマ＆モーション", "电影与动态", "시네마 & 모션");
        d("Live Moments", "Live Moments", "Momen Live", "Detik Live", "Momentos Live", "Momentos Live", "Moments Live", "Live-Momente", "Momenti Live", "Canlı Anlar", "Khoảnh khắc Live", "ライブの瞬間", "实况瞬间", "라이브 순간");
        d("SmoothCam Collections", "SmoothCam Collections", "Koleksi SmoothCam", "Koleksi SmoothCam", "Colecciones de SmoothCam", "Coleções do SmoothCam", "Collections SmoothCam", "SmoothCam-Sammlungen", "Raccolte SmoothCam", "SmoothCam Koleksiyonları", "Bộ sưu tập SmoothCam", "SmoothCamコレクション", "SmoothCam 精选集", "SmoothCam 컬렉션");
        d("Tidak bisa memutar video ini", "Can't play this video", "Tidak bisa memutar video ini", "Tidak dapat memainkan video ini", "No se puede reproducir este vídeo", "Não é possível reproduzir este vídeo", "Impossible de lire cette vidéo", "Dieses Video kann nicht abgespielt werden", "Impossibile riprodurre questo video", "Bu video oynatılamıyor", "Không thể phát video này", "このビデオは再生できません", "无法播放此视频", "이 동영상을 재생할 수 없습니다");
        d("Codec video tidak didukung", "Video codec not supported", "Codec video tidak didukung", "Codec video tidak disokong", "Códec de vídeo no compatible", "Codec de vídeo não suportado", "Codec vidéo non pris en charge", "Video-Codec nicht unterstützt", "Codec video non supportato", "Video kodeği desteklenmiyor", "Codec video không được hỗ trợ", "ビデオコーデックは非対応です", "不支持该视频编码", "지원되지 않는 비디오 코덱입니다");
        d("Gagal membuka menu bagikan", "Couldn't open the share menu", "Gagal membuka menu bagikan", "Gagal membuka menu kongsi", "No se pudo abrir el menú de compartir", "Não foi possível abrir o menu de compartilhamento", "Impossible d’ouvrir le menu de partage", "Teilen-Menü konnte nicht geöffnet werden", "Impossibile aprire il menu di condivisione", "Paylaşım menüsü açılamadı", "Không thể mở menu chia sẻ", "共有メニューを開けませんでした", "无法打开分享菜单", "공유 메뉴를 열 수 없습니다");
        d("Gagal membagikan file", "Failed to share file", "Gagal membagikan file", "Gagal berkongsi fail", "Error al compartir el archivo", "Falha ao compartilhar o arquivo", "Échec du partage du fichier", "Datei konnte nicht geteilt werden", "Condivisione del file non riuscita", "Dosya paylaşılamadı", "Chia sẻ tệp thất bại", "ファイルを共有できませんでした", "分享文件失败", "파일을 공유하지 못했습니다");
        d("Tidak ada aplikasi editor ditemukan", "No editor app found", "Tidak ada aplikasi editor ditemukan", "Tiada aplikasi editor ditemui", "No se encontró ninguna app de edición", "Nenhum app de edição encontrado", "Aucune application d’édition trouvée", "Keine Bearbeitungs-App gefunden", "Nessuna app di editing trovata", "Düzenleme uygulaması bulunamadı", "Không tìm thấy ứng dụng chỉnh sửa", "編集アプリが見つかりません", "未找到编辑应用", "편집 앱을 찾을 수 없습니다");
        d("Edit dengan editor pihak ke-3", "Edit with a third-party editor", "Edit dengan editor pihak ke-3", "Edit dengan editor pihak ketiga", "Editar con un editor de terceros", "Editar com um editor de terceiros", "Modifier avec un éditeur tiers", "Mit Drittanbieter-Editor bearbeiten", "Modifica con un editor di terze parti", "Üçüncü taraf düzenleyiciyle düzenle", "Chỉnh sửa bằng trình chỉnh sửa bên thứ ba", "サードパーティのエディタで編集", "使用第三方编辑器编辑", "서드파티 편집기로 편집");
        d("Disalin ke clipboard", "Copied to clipboard", "Disalin ke clipboard", "Disalin ke papan klip", "Copiado al portapapeles", "Copiado para a área de transferência", "Copié dans le presse-papiers", "In die Zwischenablage kopiert", "Copiato negli appunti", "Panoya kopyalandı", "Đã sao chép vào bộ nhớ tạm", "クリップボードにコピーしました", "已拷贝到剪贴板", "클립보드에 복사됨");
        d("Menduplikasi...", "Duplicating...", "Menduplikasi...", "Menduplikasi...", "Duplicando...", "Duplicando...", "Duplication…", "Wird dupliziert...", "Duplicazione...", "Çoğaltılıyor...", "Đang nhân bản...", "複製中...", "正在复制…", "복제 중...");
        d("Duplikat disimpan", "Duplicate saved", "Duplikat disimpan", "Pendua disimpan", "Duplicado guardado", "Duplicata salva", "Doublon enregistré", "Duplikat gesichert", "Duplicato salvato", "Kopya kaydedildi", "Đã lưu bản sao", "複製を保存しました", "已保存副本", "복제본이 저장됨");
        d("Gagal menduplikasi file", "Failed to duplicate file", "Gagal menduplikasi file", "Gagal menduplikasi fail", "Error al duplicar el archivo", "Falha ao duplicar o arquivo", "Échec de la duplication", "Duplizieren fehlgeschlagen", "Duplicazione non riuscita", "Dosya çoğaltılamadı", "Nhân bản tệp thất bại", "複製に失敗しました", "复制文件失败", "파일을 복제하지 못했습니다");
        d("Disembunyikan (bisa dipulihkan di menu Add To)", "Hidden (restore from the Add To menu)", "Disembunyikan (bisa dipulihkan di menu Add To)", "Disembunyikan (boleh dipulihkan di menu Add To)", "Oculto (restaura desde el menú Añadir a)", "Oculto (restaure no menu Adicionar a)", "Masqué (à restaurer via le menu Ajouter à)", "Ausgeblendet (über das Menü „Hinzufügen zu“ wiederherstellen)", "Nascosto (ripristina dal menu Aggiungi a)", "Gizlendi (Ekle menüsünden geri yüklenebilir)", "Đã ẩn (khôi phục từ menu Thêm vào)", "非表示にしました（「追加先」メニューから復元できます）", "已隐藏（可在“添加到”菜单中恢复）", "가려짐 (추가 메뉴에서 복원 가능)");
        d("Butuh minimal 2 media untuk Slideshow", "At least 2 items are needed for a slideshow", "Butuh minimal 2 media untuk Slideshow", "Perlu sekurang-kurangnya 2 media untuk tayangan slaid", "Se necesitan al menos 2 elementos para la presentación", "São necessários pelo menos 2 itens para a apresentação", "Il faut au moins 2 éléments pour un diaporama", "Für eine Diashow sind mindestens 2 Objekte nötig", "Servono almeno 2 elementi per una presentazione", "Slayt gösterisi için en az 2 öğe gerekli", "Cần ít nhất 2 mục để trình chiếu", "スライドショーには2つ以上の項目が必要です", "幻灯片放映至少需要 2 个项目", "슬라이드쇼에는 항목이 2개 이상 필요합니다");
        d("Slideshow dimulai (ketuk layar untuk berhenti)", "Slideshow started (tap the screen to stop)", "Slideshow dimulai (ketuk layar untuk berhenti)", "Tayangan slaid bermula (ketik skrin untuk berhenti)", "Presentación iniciada (toca la pantalla para detener)", "Apresentação iniciada (toque na tela para parar)", "Diaporama lancé (touchez l’écran pour arrêter)", "Diashow gestartet (Bildschirm antippen zum Beenden)", "Presentazione avviata (tocca lo schermo per fermare)", "Slayt gösterisi başladı (durdurmak için ekrana dokunun)", "Đã bắt đầu trình chiếu (chạm màn hình để dừng)", "スライドショーを開始しました（画面をタップして停止）", "幻灯片放映已开始（点按屏幕停止）", "슬라이드쇼 시작됨 (화면을 탭하면 중지)");
        d("Media tersembunyi dipulihkan", "Hidden media restored", "Media tersembunyi dipulihkan", "Media tersembunyi dipulihkan", "Medios ocultos restaurados", "Mídia oculta restaurada", "Médias masqués restaurés", "Ausgeblendete Medien wiederhergestellt", "Contenuti nascosti ripristinati", "Gizli medya geri yüklendi", "Đã khôi phục phương tiện bị ẩn", "非表示のメディアを復元しました", "已恢复隐藏的媒体", "숨긴 미디어가 복원됨");
        d("Tanggal & waktu diperbarui", "Date & time updated", "Tanggal & waktu diperbarui", "Tarikh & masa dikemas kini", "Fecha y hora actualizadas", "Data e hora atualizadas", "Date et heure mises à jour", "Datum & Uhrzeit aktualisiert", "Data e ora aggiornate", "Tarih ve saat güncellendi", "Đã cập nhật ngày & giờ", "日付と時刻を更新しました", "日期与时间已更新", "날짜 및 시간이 업데이트됨");
        d("Gagal menghapus file", "Failed to delete file", "Gagal menghapus file", "Gagal memadam fail", "Error al eliminar el archivo", "Falha ao excluir o arquivo", "Échec de la suppression", "Löschen fehlgeschlagen", "Eliminazione non riuscita", "Dosya silinemedi", "Xóa tệp thất bại", "削除に失敗しました", "删除文件失败", "파일을 삭제하지 못했습니다");
        d("Dihapus", "Deleted", "Dihapus", "Dipadam", "Eliminado", "Excluído", "Supprimé", "Gelöscht", "Eliminato", "Silindi", "Đã xóa", "削除しました", "已删除", "삭제됨");
        d("Gagal mengekspor klip Live Photo", "Failed to export Motion Photo clip", "Gagal mengekspor klip Motion Photo", "Gagal mengeksport klip Motion Photo", "Error al exportar el clip de Motion Photo", "Falha ao exportar o clipe da Motion Photo", "Échec de l’export du clip Motion Photo", "Live-Photo-Clip konnte nicht exportiert werden", "Esportazione della clip Motion Photo non riuscita", "Motion Photo klibi dışa aktarılamadı", "Xuất clip Motion Photo thất bại", "Motion Photoクリップの書き出しに失敗しました", "导出实况照片片段失败", "Motion Photo 클립을 내보내지 못했습니다");
        d("Klip Live Photo disimpan ke MP4", "Motion Photo clip saved as MP4", "Klip Motion Photo disimpan ke MP4", "Klip Motion Photo disimpan sebagai MP4", "Clip de Motion Photo guardado como MP4", "Clipe da Motion Photo salvo como MP4", "Clip Motion Photo enregistré en MP4", "Live-Photo-Clip als MP4 gesichert", "Clip Motion Photo salvata come MP4", "Motion Photo klibi MP4 olarak kaydedildi", "Đã lưu clip Motion Photo dạng MP4", "Motion PhotoクリップをMP4で保存しました", "实况照片片段已存为 MP4", "Motion Photo 클립이 MP4로 저장됨");
        d("Pilih Tahun", "Select Year", "Pilih Tahun", "Pilih Tahun", "Seleccionar año", "Selecionar ano", "Choisir l’année", "Jahr wählen", "Seleziona anno", "Yıl Seç", "Chọn năm", "年を選択", "选择年份", "연도 선택");
        d("Disimpan ke SmoothCam", "Saved to SmoothCam", "Disimpan ke SmoothCam", "Disimpan ke SmoothCam", "Guardado en SmoothCam", "Salvo no SmoothCam", "Enregistré dans SmoothCam", "In SmoothCam gesichert", "Salvato in SmoothCam", "SmoothCam'e kaydedildi", "Đã lưu vào SmoothCam", "SmoothCamに保存しました", "已存入 SmoothCam", "SmoothCam에 저장됨");
        d("Video disimpan ke SmoothCam", "Video saved to SmoothCam", "Video disimpan ke SmoothCam", "Video disimpan ke SmoothCam", "Vídeo guardado en SmoothCam", "Vídeo salvo no SmoothCam", "Vidéo enregistrée dans SmoothCam", "Video in SmoothCam gesichert", "Video salvato in SmoothCam", "Video SmoothCam'e kaydedildi", "Đã lưu video vào SmoothCam", "ビデオをSmoothCamに保存しました", "视频已存入 SmoothCam", "동영상이 SmoothCam에 저장됨");
        d("Gagal menyimpan foto", "Failed to save photo", "Gagal menyimpan foto", "Gagal menyimpan foto", "Error al guardar la foto", "Falha ao salvar a foto", "Échec de l’enregistrement de la photo", "Foto konnte nicht gesichert werden", "Salvataggio della foto non riuscito", "Fotoğraf kaydedilemedi", "Lưu ảnh thất bại", "写真を保存できませんでした", "保存照片失败", "사진을 저장하지 못했습니다");
        d("Gagal menyimpan video", "Failed to save video", "Gagal menyimpan video", "Gagal menyimpan video", "Error al guardar el vídeo", "Falha ao salvar o vídeo", "Échec de l’enregistrement de la vidéo", "Video konnte nicht gesichert werden", "Salvataggio del video non riuscito", "Video kaydedilemedi", "Lưu video thất bại", "ビデオを保存できませんでした", "保存视频失败", "동영상을 저장하지 못했습니다");
        d("Menyimpan hasil edit...", "Saving edits...", "Menyimpan hasil edit...", "Menyimpan suntingan...", "Guardando ediciones...", "Salvando edições...", "Enregistrement des modifications…", "Änderungen werden gesichert...", "Salvataggio delle modifiche...", "Düzenlemeler kaydediliyor...", "Đang lưu chỉnh sửa...", "編集内容を保存中...", "正在保存编辑…", "편집 내용 저장 중...");
        d("Menyimpan video...", "Saving video...", "Menyimpan video...", "Menyimpan video...", "Guardando vídeo...", "Salvando vídeo...", "Enregistrement de la vidéo…", "Video wird gesichert...", "Salvataggio del video...", "Video kaydediliyor...", "Đang lưu video...", "ビデオを保存中...", "正在保存视频…", "동영상 저장 중...");
        d("Appearance", "Appearance", "Tampilan", "Penampilan", "Apariencia", "Aparência", "Apparence", "Erscheinungsbild", "Aspetto", "Görünüm", "Giao diện", "外観", "外观", "화면 스타일");
        d("Brightness", "Brightness", "Kecerahan", "Kecerahan", "Brillo", "Brilho", "Luminosité", "Helligkeit", "Luminosità", "Parlaklık", "Độ sáng", "明るさ", "亮度", "밝기");
        d("Contrast", "Contrast", "Kontras", "Kontras", "Contraste", "Contraste", "Contraste", "Kontrast", "Contrasto", "Kontrast", "Độ tương phản", "コントラスト", "对比度", "대비");
        d("Saturation", "Saturation", "Saturasi", "Ketepuan", "Saturación", "Saturação", "Saturation", "Sättigung", "Saturazione", "Doygunluk", "Độ bão hòa", "彩度", "饱和度", "채도");
        d("Exposure", "Exposure", "Eksposur", "Pendedahan", "Exposición", "Exposição", "Exposition", "Belichtung", "Esposizione", "Pozlama", "Độ phơi sáng", "露出", "曝光", "노출");
        d("Warmth", "Warmth", "Kehangatan", "Kehangatan", "Calidez", "Calor", "Chaleur", "Wärme", "Calore", "Sıcaklık", "Độ ấm", "暖かみ", "色温", "따뜻함");
        d("Straighten", "Straighten", "Luruskan", "Luruskan", "Enderezar", "Endireitar", "Redresser", "Ausrichten", "Raddrizza", "Düzelt", "Làm thẳng", "傾き補正", "校正", "수평 조정");
        d("Vertical", "Vertical", "Vertikal", "Menegak", "Vertical", "Vertical", "Vertical", "Vertikal", "Verticale", "Dikey", "Dọc", "垂直", "垂直", "수직");
        d("Horizontal", "Horizontal", "Horizontal", "Mendatar", "Horizontal", "Horizontal", "Horizontal", "Horizontal", "Orizzontale", "Yatay", "Ngang", "水平", "水平", "수평");
        d("Filters", "Filters", "Filter", "Penapis", "Filtros", "Filtros", "Filtres", "Filter", "Filtri", "Filtreler", "Bộ lọc", "フィルタ", "滤镜", "필터");
        d("Crop", "Crop", "Pangkas", "Pangkas", "Recortar", "Cortar", "Recadrer", "Zuschneiden", "Ritaglia", "Kırp", "Cắt", "切り取り", "裁剪", "자르기");
        d("Done", "Done", "Selesai", "Selesai", "OK", "Concluído", "OK", "Fertig", "Fine", "Bitti", "Xong", "完了", "完成", "완료");
        d("Done Draw", "Done Drawing", "Selesai Menggambar", "Selesai Melukis", "Terminar dibujo", "Concluir desenho", "Terminer le dessin", "Zeichnen beenden", "Fine disegno", "Çizimi Bitir", "Xong vẽ", "描画を終了", "完成绘制", "그리기 완료");
        d("Copy Edits", "Copy Edits", "Salin Edit", "Salin Suntingan", "Copiar ediciones", "Copiar edições", "Copier les modifications", "Bearbeitungen kopieren", "Copia modifiche", "Düzenlemeleri Kopyala", "Sao chép chỉnh sửa", "編集内容をコピー", "拷贝编辑", "편집 내용 복사");
        d("Paste Edits", "Paste Edits", "Tempel Edit", "Tampal Suntingan", "Pegar ediciones", "Colar edições", "Coller les modifications", "Bearbeitungen einsetzen", "Incolla modifiche", "Düzenlemeleri Yapıştır", "Dán chỉnh sửa", "編集内容をペースト", "粘贴编辑", "편집 내용 붙여넣기");
        d("Save as Duplicate", "Save as Duplicate", "Simpan sebagai Duplikat", "Simpan sebagai Pendua", "Guardar como duplicado", "Salvar como duplicata", "Enregistrer comme doublon", "Als Duplikat sichern", "Salva come duplicato", "Kopya Olarak Kaydet", "Lưu dưới dạng bản sao", "複製として保存", "存储为副本", "복제본으로 저장");
        d("Markup", "Markup", "Markup", "Markup", "Marcado", "Marcação", "Annotation", "Markierung", "Annotazione", "İşaretleme", "Đánh dấu", "マークアップ", "标记", "마크업");
        d("Undo", "Undo", "Urungkan", "Buat asal", "Deshacer", "Desfazer", "Annuler", "Widerrufen", "Annulla", "Geri Al", "Hoàn tác", "取り消す", "还原", "실행 취소");
        d("Redo", "Redo", "Ulangi", "Buat semula", "Rehacer", "Refazer", "Rétablir", "Wiederholen", "Ripristina", "Yinele", "Làm lại", "やり直す", "重做", "다시 실행");
        d("Lock Aspect Ratio", "Lock Aspect Ratio", "Kunci Rasio Aspek", "Kunci Nisbah Aspek", "Bloquear relación de aspecto", "Bloquear proporção", "Verrouiller le format", "Seitenverhältnis sperren", "Blocca proporzioni", "En Boy Oranını Kilitle", "Khóa tỷ lệ khung hình", "縦横比を固定", "锁定长宽比", "비율 고정");
        d("Red-Eye", "Red-Eye", "Mata Merah", "Mata Merah", "Ojos rojos", "Olhos vermelhos", "Yeux rouges", "Rote Augen", "Occhi rossi", "Kırmızı Göz", "Mắt đỏ", "赤目", "红眼", "적목");
        d("Edit di Editor Pihak Ke-3", "Edit in Third-Party Editor", "Edit di Editor Pihak Ke-3", "Edit di Editor Pihak Ketiga", "Editar en editor de terceros", "Editar em editor de terceiros", "Modifier dans un éditeur tiers", "In Drittanbieter-Editor bearbeiten", "Modifica in editor di terze parti", "Üçüncü Taraf Düzenleyicide Düzenle", "Chỉnh sửa trong trình chỉnh sửa bên thứ ba", "サードパーティのエディタで編集", "在第三方编辑器中编辑", "서드파티 편집기에서 편집");
        d("%d items", "%d items", "%d item", "%d item", "%d elementos", "%d itens", "%d éléments", "%d Objekte", "%d elementi", "%d öğe", "%d mục", "%d項目", "%d 个项目", "%d개 항목");
        d("%d Selected", "%d Selected", "%d Dipilih", "%d Dipilih", "%d seleccionados", "%d selecionados", "%d sélectionnés", "%d ausgewählt", "%d selezionati", "%d seçildi", "Đã chọn %d", "%d件を選択中", "已选择 %d 项", "%d개 선택됨");
        d("%d Results", "%d Results", "%d Hasil", "%d Hasil", "%d resultados", "%d resultados", "%d résultats", "%d Ergebnisse", "%d risultati", "%d sonuç", "%d kết quả", "%d件の結果", "%d 个结果", "결과 %d개");
        d("No results for \"%s\"", "No results for \"%s\"", "Tidak ada hasil untuk \"%s\"", "Tiada hasil untuk \"%s\"", "Sin resultados para \"%s\"", "Nenhum resultado para \"%s\"", "Aucun résultat pour « %s »", "Keine Ergebnisse für „%s“", "Nessun risultato per \"%s\"", "\"%s\" için sonuç yok", "Không có kết quả cho \"%s\"", "「%s」の結果はありません", "没有“%s”的结果", "\"%s\"에 대한 결과 없음");
        d("Delete %d items?", "Delete %d items?", "Hapus %d item?", "Padam %d item?", "¿Eliminar %d elementos?", "Excluir %d itens?", "Supprimer %d éléments ?", "%d Objekte löschen?", "Eliminare %d elementi?", "%d öğe silinsin mi?", "Xóa %d mục?", "%d項目を削除しますか？", "删除 %d 个项目？", "%d개 항목을 삭제할까요?");
        d("Delete Photo?", "Delete Photo?", "Hapus Foto?", "Padam Foto?", "¿Eliminar foto?", "Excluir foto?", "Supprimer la photo ?", "Foto löschen?", "Eliminare la foto?", "Fotoğraf silinsin mi?", "Xóa ảnh?", "写真を削除しますか？", "删除照片？", "사진을 삭제할까요?");
        d("Delete Video?", "Delete Video?", "Hapus Video?", "Padam Video?", "¿Eliminar vídeo?", "Excluir vídeo?", "Supprimer la vidéo ?", "Video löschen?", "Eliminare il video?", "Video silinsin mi?", "Xóa video?", "ビデオを削除しますか？", "删除视频？", "동영상을 삭제할까요?");
        d("Select Month (%s)", "Select Month (%s)", "Pilih Bulan (%s)", "Pilih Bulan (%s)", "Seleccionar mes (%s)", "Selecionar mês (%s)", "Choisir le mois (%s)", "Monat wählen (%s)", "Seleziona mese (%s)", "Ay Seç (%s)", "Chọn tháng (%s)", "月を選択 (%s)", "选择月份 (%s)", "월 선택 (%s)");
        d("No media in category %s yet.", "No media in category %s yet.", "Belum ada media di kategori %s.", "Belum ada media dalam kategori %s.", "Aún no hay medios en la categoría %s.", "Ainda não há mídia na categoria %s.", "Aucun média dans la catégorie %s.", "Noch keine Medien in der Kategorie %s.", "Nessun contenuto nella categoria %s.", "%s kategorisinde henüz medya yok.", "Chưa có phương tiện trong mục %s.", "カテゴリ「%s」にメディアはまだありません。", "“%s”分类中还没有媒体。", "%s 카테고리에 미디어가 없습니다.");
        d("%d Item", "%d Item", "%d Item", "%d Item", "%d elemento", "%d item", "%d élément", "%d Objekt", "%d elemento", "%d öğe", "%d mục", "%d項目", "%d 个项目", "%d개 항목");
        d("SmoothCam • %d items", "SmoothCam • %d items", "SmoothCam • %d item", "SmoothCam • %d item", "SmoothCam • %d elementos", "SmoothCam • %d itens", "SmoothCam • %d éléments", "SmoothCam • %d Objekte", "SmoothCam • %d elementi", "SmoothCam • %d öğe", "SmoothCam • %d mục", "SmoothCam • %d項目", "SmoothCam • %d 个项目", "SmoothCam • %d개 항목");
        d("%d items (Tap reset)", "%d items (Tap to reset)", "%d item (Ketuk untuk reset)", "%d item (Ketik untuk tetap semula)", "%d elementos (toca para restablecer)", "%d itens (toque para redefinir)", "%d éléments (touchez pour réinitialiser)", "%d Objekte (Tippen zum Zurücksetzen)", "%d elementi (tocca per reimpostare)", "%d öğe (sıfırlamak için dokun)", "%d mục (chạm để đặt lại)", "%d項目（タップでリセット）", "%d 个项目（点按重置）", "%d개 항목 (탭하여 초기화)");
        d("All SmoothCam", "All SmoothCam", "Semua SmoothCam", "Semua SmoothCam", "Todo SmoothCam", "Tudo SmoothCam", "Tout SmoothCam", "Alle SmoothCam", "Tutto SmoothCam", "Tüm SmoothCam", "Tất cả SmoothCam", "すべてのSmoothCam", "全部 SmoothCam", "모든 SmoothCam");
        d("Remove from Favourites", "Remove from Favourites", "Hapus dari Favorit", "Buang dari Kegemaran", "Quitar de favoritos", "Remover dos favoritos", "Retirer des favoris", "Aus Favoriten entfernen", "Rimuovi dai preferiti", "Favorilerden Kaldır", "Xóa khỏi Yêu thích", "お気に入りから削除", "从个人收藏移除", "즐겨찾기에서 제거");
        d("Add to Favourites", "Add to Favourites", "Tambahkan ke Favorit", "Tambah ke Kegemaran", "Añadir a favoritos", "Adicionar aos favoritos", "Ajouter aux favoris", "Zu Favoriten hinzufügen", "Aggiungi ai preferiti", "Favorilere Ekle", "Thêm vào Yêu thích", "お気に入りに追加", "添加到个人收藏", "즐겨찾기에 추가");
        d("Save Live Photo Clip as MP4", "Save Motion Photo Clip as MP4", "Simpan Klip Motion Photo sebagai MP4", "Simpan Klip Motion Photo sebagai MP4", "Guardar clip de Motion Photo como MP4", "Salvar clipe de Motion Photo como MP4", "Enregistrer le clip Motion Photo en MP4", "Live-Photo-Clip als MP4 sichern", "Salva clip Motion Photo come MP4", "Motion Photo Klibini MP4 Olarak Kaydet", "Lưu clip Motion Photo dạng MP4", "Motion PhotoクリップをMP4で保存", "将实况照片片段存为 MP4", "Motion Photo 클립을 MP4로 저장");
        d("Open in External App", "Open in External App", "Buka di Aplikasi Eksternal", "Buka dalam Apl Luaran", "Abrir en app externa", "Abrir em app externo", "Ouvrir dans une app externe", "In externer App öffnen", "Apri in app esterna", "Harici Uygulamada Aç", "Mở trong ứng dụng ngoài", "外部アプリで開く", "在外部应用中打开", "외부 앱에서 열기");
        d("Show All Hidden Media (%d)", "Show All Hidden Media (%d)", "Tampilkan Semua Media Tersembunyi (%d)", "Papar Semua Media Tersembunyi (%d)", "Mostrar todos los medios ocultos (%d)", "Mostrar toda mídia oculta (%d)", "Afficher tous les médias masqués (%d)", "Alle ausgeblendeten Medien zeigen (%d)", "Mostra tutti i contenuti nascosti (%d)", "Tüm Gizli Medyayı Göster (%d)", "Hiện tất cả mục đã ẩn (%d)", "非表示のメディアをすべて表示 (%d)", "显示所有隐藏媒体 (%d)", "숨긴 미디어 모두 보기 (%d)");
        d("View All in Library Grid", "View All in Library Grid", "Lihat Semua di Grid Pustaka", "Lihat Semua di Grid Pustaka", "Ver todo en la cuadrícula", "Ver tudo na grade", "Tout afficher dans la grille", "Alle im Mediathek-Raster ansehen", "Vedi tutto nella griglia", "Kitaplık Izgarasında Tümünü Gör", "Xem tất cả trong lưới thư viện", "ライブラリグリッドですべて表示", "在图库网格中查看全部", "보관함 격자에서 모두 보기");
        d("Photo", "Photo", "Foto", "Foto", "Foto", "Foto", "Photo", "Foto", "Foto", "Fotoğraf", "Ảnh", "写真", "照片", "사진");
        d("Video", "Video", "Video", "Video", "Vídeo", "Vídeo", "Vidéo", "Video", "Video", "Video", "Video", "ビデオ", "视频", "비디오");
        d("VIDEO", "VIDEO", "VIDEO", "VIDEO", "VÍDEO", "VÍDEO", "VIDÉO", "VIDEO", "VIDEO", "VİDEO", "VIDEO", "ビデオ", "视频", "비디오");
        d("Recently\nViewed", "Recently\nViewed", "Baru\nDilihat", "Baru\nDilihat", "Visto\nreciente", "Visto\nrecente", "Vus\nrécemment", "Zuletzt\ngesehen", "Visti\ndi recente", "Son\nGörüntülenen", "Đã xem\ngần đây", "最近\n表示", "最近\n查看", "최근\n본 항목");
        d("Saved\nFavs", "Saved\nFavs", "Favorit\nTersimpan", "Kegemaran\nDisimpan", "Favoritos\nguardados", "Favoritos\nsalvos", "Favoris\nsauvés", "Gesicherte\nFavoriten", "Preferiti\nsalvati", "Kayıtlı\nFavoriler", "Yêu thích\nđã lưu", "保存した\nお気に入り", "已保存的\n收藏", "저장된\n즐겨찾기");
        d("Live\nPhotos", "Live\nPhotos", "Live\nPhoto", "Live\nPhoto", "Live\nPhotos", "Live\nPhotos", "Live\nPhotos", "Live\nPhotos", "Live\nPhoto", "Live\nPhoto", "Live\nPhoto", "ライブ\nフォト", "实况\n照片", "라이브\n포토");
        d("Vivid", "Vivid", "Cerlang", "Cerah", "Vívido", "Vívido", "Éclatant", "Strahlend", "Vivido", "Canlı", "Rực rỡ", "ビビッド", "鲜明", "선명하게");
        d("Warm", "Warm", "Hangat", "Hangat", "Cálido", "Quente", "Chaud", "Warm", "Caldo", "Sıcak", "Ấm", "暖かい", "暖色", "따뜻하게");
        d("Cool", "Cool", "Sejuk", "Sejuk", "Frío", "Frio", "Froid", "Kalt", "Freddo", "Soğuk", "Lạnh", "クール", "冷色", "차갑게");
        d("Mono", "Mono", "Mono", "Mono", "Mono", "Mono", "Mono", "Mono", "Mono", "Mono", "Đơn sắc", "モノ", "单色", "모노");
        d("Noir", "Noir", "Noir", "Noir", "Noir", "Noir", "Noir", "Noir", "Noir", "Noir", "Noir", "ノアール", "银色色调", "느와르");
        d("Dramatic", "Dramatic", "Dramatis", "Dramatik", "Dramático", "Dramático", "Spectaculaire", "Dramatisch", "Drammatico", "Dramatik", "Kịch tính", "ドラマチック", "反差色", "드라마틱");
        d("Dark ›", "Dark ›", "Gelap ›", "Gelap ›", "Oscuro ›", "Escuro ›", "Sombre ›", "Dunkel ›", "Scuro ›", "Koyu ›", "Tối ›", "ダーク ›", "深色 ›", "다크 ›");
        d("Light ›", "Light ›", "Terang ›", "Terang ›", "Claro ›", "Claro ›", "Clair ›", "Hell ›", "Chiaro ›", "Açık ›", "Sáng ›", "ライト ›", "浅色 ›", "라이트 ›");
        d("On", "On", "Aktif", "Aktif", "Sí", "Ativado", "Oui", "Ein", "Attivo", "Açık", "Bật", "オン", "开", "켬");
        d("Intensity %d%%", "Intensity %d%%", "Intensitas %d%%", "Keamatan %d%%", "Intensidad %d%%", "Intensidade %d%%", "Intensité %d%%", "Intensität %d%%", "Intensità %d%%", "Yoğunluk %d%%", "Cường độ %d%%", "強度 %d%%", "强度 %d%%", "강도 %d%%");
        d("Straighten %.0f°", "Straighten %.0f°", "Luruskan %.0f°", "Luruskan %.0f°", "Enderezar %.0f°", "Endireitar %.0f°", "Redresser %.0f°", "Ausrichten %.0f°", "Raddrizza %.0f°", "Düzelt %.0f°", "Làm thẳng %.0f°", "傾き補正 %.0f°", "校正 %.0f°", "수평 %.0f°");
        d("Vertical %.0f", "Vertical %.0f", "Vertikal %.0f", "Menegak %.0f", "Vertical %.0f", "Vertical %.0f", "Vertical %.0f", "Vertikal %.0f", "Verticale %.0f", "Dikey %.0f", "Dọc %.0f", "垂直 %.0f", "垂直 %.0f", "수직 %.0f");
        d("Horizontal %.0f", "Horizontal %.0f", "Horizontal %.0f", "Mendatar %.0f", "Horizontal %.0f", "Horizontal %.0f", "Horizontal %.0f", "Horizontal %.0f", "Orizzontale %.0f", "Yatay %.0f", "Ngang %.0f", "水平 %.0f", "水平 %.0f", "수평 %.0f");
        d("Recently Deleted", "Recently Deleted", "Baru Dihapus", "Baru Dipadam", "Eliminado", "Apagados", "Supprimés récemment", "Zuletzt gelöscht", "Eliminati di recente", "Son Silinenler", "Đã xóa gần đây", "最近削除した項目", "最近删除", "최근 삭제된 항목");
        d("Move to Trash?", "Move to Trash?", "Pindahkan ke Kotak Sampah?", "Alih ke Sampah?", "¿Mover a la papelera?", "Mover para o lixo?", "Placer dans la corbeille ?", "In den Papierkorb?", "Spostare nel cestino?", "Çöp Kutusuna Taşınsın mı?", "Chuyển vào thùng rác?", "ゴミ箱に移動しますか？", "移入废纸篓？", "휴지통으로 이동할까요?");
        d("Move %d items to Trash?", "Move %d items to Trash?", "Pindahkan %d item ke Kotak Sampah?", "Alih %d item ke Sampah?", "¿Mover %d elementos a la papelera?", "Mover %d itens para o lixo?", "Placer %d éléments dans la corbeille ?", "%d Objekte in den Papierkorb?", "Spostare %d elementi nel cestino?", "%d öğe Çöp Kutusuna taşınsın mi?", "Chuyển %d mục vào thùng rác?", "%d項目をゴミ箱に移動しますか？", "将 %d 个项目移入废纸篓？", "%d개 항목을 휴지통으로 이동할까요?");
        d("Permanently delete %d items?", "Permanently delete %d items?", "Hapus permanen %d item?", "Padam kekal %d item?", "¿Eliminar definitivamente %d elementos?", "Excluir permanentemente %d itens?", "Supprimer définitivement %d éléments ?", "%d Objekte endgültig löschen?", "Eliminare definitivamente %d elementi?", "%d öğe kalıcı olarak silinsin mi?", "Xóa vĩnh viễn %d mục?", "%d項目を完全に削除しますか？", "永久删除 %d 个项目？", "%d개 항목을 영구 삭제할까요?");
        d("Delete Permanently?", "Delete Permanently?", "Hapus Permanen?", "Padam Kekal?", "¿Eliminar definitivamente?", "Excluir permanentemente?", "Supprimer définitivement ?", "Endgültig löschen?", "Eliminare definitivamente?", "Kalıcı Olarak Silinsin mi?", "Xóa vĩnh viễn?", "完全に削除しますか？", "永久删除？", "영구 삭제할까요?");
        d("Items in Recently Deleted are permanently deleted after 7 days.", "Items in Recently Deleted are permanently deleted after 7 days.", "Foto & video di Baru Dihapus akan dihapus permanen setelah 7 hari.", "Foto & video akan dipadam kekal selepas 7 hari.", "Los elementos se eliminarán definitivamente tras 7 días.", "Os itens são apagados permanentemente após 7 dias.", "Les éléments sont supprimés définitivement après 7 jours.", "Elemente werden nach 7 Tagen endgültig gelöscht.", "Gli elementi vengono eliminati definitivamente dopo 7 giorni.", "Öğeler 7 gün sonra kalıcı olarak silinir.", "Các mục sẽ bị xóa vĩnh viễn sau 7 ngày.", "項目は7日後に完全に削除されます。", "项目将在 7 天后永久删除。", "항목은 7일 후 영구 삭제됩니다.");
        d("Moved to Recently Deleted (7 days)", "Moved to Recently Deleted (7 days)", "Dipindahkan ke Baru Dihapus (7 hari)", "Dialih ke Baru Dipadam (7 hari)", "Movido a Eliminado (7 días)", "Movido para Apagados (7 dias)", "Placé dans Supprimés récemment (7 j)", "In Zuletzt gelöscht verschoben (7 Tage)", "Spostato in Eliminati di recente (7 giorni)", "Son Silinenler'e taşındı (7 gün)", "Đã chuyển vào Đã xóa gần đây (7 ngày)", "「最近削除した項目」に移動しました (7日間)", "已移至“最近删除”(7天)", "최근 삭제된 항목으로 이동됨 (7일)");
        d("Moved %d items to Recently Deleted (7 days)", "Moved %d items to Recently Deleted (7 days)", "%d item dipindahkan ke Baru Dihapus (7 hari)", "%d item dialih ke Baru Dipadam (7 hari)", "%d elementos movidos (7 días)", "%d itens movidos (7 dias)", "%d éléments placés dans Supprimés (7 j)", "%d Objekte verschoben (7 Tage)", "%d elementi spostati (7 giorni)", "%d öğe taşındı (7 gün)", "Đã chuyển %d mục (7 ngày)", "%d項目を移動しました (7日間)", "已将 %d 个项目移至最近删除 (7天)", "%d개 항목 이동됨 (7일)");
        d("Restore", "Restore", "Pulihkan", "Pulihkan", "Restaurar", "Restaurar", "Restaurer", "Wiederherstellen", "Ripristina", "Geri Yükle", "Khôi phục", "復元", "恢复", "복원");
        d("Restore All", "Restore All", "Pulihkan Semua", "Pulihkan Semua", "Restaurar todo", "Restaurar tudo", "Tout restaurer", "Alle wiederherstellen", "Ripristina tutto", "Tümünü Geri Yükle", "Khôi phục tất cả", "すべて復元", "全部恢复", "모두 복원");
        d("Delete All", "Delete All", "Hapus Semua", "Padam Semua", "Eliminar todo", "Excluir tudo", "Tout supprimer", "Alle löschen", "Elimina tutto", "Tümünü Sil", "Xóa tất cả", "すべて削除", "全部删除", "모두 삭제");
        d("Delete Permanently", "Delete Permanently", "Hapus Permanen", "Padam Kekal", "Eliminar definitivamente", "Excluir permanentemente", "Supprimer définitivement", "Endgültig löschen", "Elimina definitivamente", "Kalıcı Olarak Sil", "Xóa vĩnh viễn", "完全に削除", "永久删除", "영구 삭제");
        d("Restored", "Restored", "Dipulihkan", "Dipulihkan", "Restaurado", "Restaurado", "Restauré", "Wiederhergestellt", "Ripristinato", "Geri Yüklendi", "Đã khôi phục", "復元しました", "已恢复", "복원됨");
        d("Restored %d items", "Restored %d items", "%d item dipulihkan", "%d item dipulihkan", "%d elementos restaurados", "%d itens restaurados", "%d éléments restaurés", "%d Objekte wiederhergestellt", "%d elementi ripristinati", "%d öğe geri yüklendi", "Đã khôi phục %d mục", "%d項目を復元しました", "已恢复 %d 个项目", "%d개 항목 복원됨");
        d("%dd left", "%dd left", "%d hari", "%d hari", "%d d", "%d d", "%d j", "%d T", "%d g", "%d g", "%d ngày", "残り%d日", "剩%d天", "%d일 남음");
        d("Live", "Live", "Live", "Live", "Live", "Live", "Live", "Live", "Live", "Live", "Live", "ライブ", "实况", "라이브");
        d("LIVE", "LIVE", "LIVE", "LIVE", "LIVE", "LIVE", "LIVE", "LIVE", "LIVE", "LIVE", "LIVE", "ライブ", "实况", "라이브");
        d("Make Key Photo", "Make Key Photo", "Jadikan Foto Utama", "Jadikan Foto Utama", "Foto principal", "Definir foto principal", "Définir comme photo clé", "Als Schlüsselfoto festlegen", "Imposta foto chiave", "Ana Fotoğraf Yap", "Đặt làm ảnh chính", "キー写真に設定", "设为封面帧", "대표 사진으로 지정");
        d("Key Photo updated", "Key Photo updated", "Foto utama diperbarui", "Foto utama dikemas kini", "Foto principal actualizada", "Foto principal atualizada", "Photo clé mise à jour", "Schlüsselfoto aktualisiert", "Foto chiave aggiornata", "Ana fotoğraf güncellendi", "Đã cập nhật ảnh chính", "キー写真を更新しました", "已更新封面帧", "대표 사진이 업데이트됨");
        d("Live Photo saved", "Motion Photo saved", "Foto Gerak disimpan", "Foto Gerakan disimpan", "Foto con movimiento guardada", "Foto em movimento salva", "Photo animée enregistrée", "Bewegungsfoto gesichert", "Foto in movimento salvata", "Hareketli Fotoğraf kaydedildi", "Đã lưu Ảnh chuyển động", "モーションフォトを保存しました", "动态照片已保存", "모션 포토가 저장됨");
        d("Share", "Share", "Bagikan", "Kongsi", "Compartir", "Compartilhar", "Partager", "Teilen", "Condividi", "Paylaş", "Chia sẻ", "共有", "分享", "공유");
        d("Edits copied", "Edits copied", "Editan disalin", "Suntingan disalin", "Ediciones copiadas", "Edições copiadas", "Modifications copiées", "Änderungen kopiert", "Modifiche copiate", "Düzenlemeler kopyalandı", "Đã sao chép chỉnh sửa", "編集内容をコピーしました", "已复制编辑内容", "편집 내용이 복사됨");
        d("Watermark", "Watermark", "Watermark", "Tera Air", "Marca de agua", "Marca d'água", "Filigrane", "Wasserzeichen", "Filigrana", "Filigran", "Hình mờ", "透かし", "水印", "워터마크");
        d("Mark", "Mark", "Tanda", "Tanda", "Marca", "Marca", "Marque", "Marke", "Marchio", "Damga", "Dấu", "透かし", "水印", "마크");
        d("Off", "Off", "Mati", "Mati", "No", "Desl.", "Non", "Aus", "Off", "Kapalı", "Tắt", "オフ", "关", "끄기");
        d("Auto", "Auto", "Otomatis", "Auto", "Auto", "Auto", "Auto", "Auto", "Auto", "Oto", "Tự động", "自動", "自动", "자동");
        d("Custom", "Custom", "Kustom", "Tersuai", "Personalizado", "Personalizado", "Perso", "Benutzerdef.", "Personalizza", "Özel", "Tùy chỉnh", "カスタム", "自定义", "사용자 지정");
        d("Device Name", "Device Name", "Nama Perangkat", "Nama Peranti", "Nombre del dispositivo", "Nome do dispositivo", "Nom de l'appareil", "Gerätename", "Nome dispositivo", "Cihaz Adı", "Tên thiết bị", "デバイス名", "设备名称", "기기 이름");
        d("Location", "Location", "Lokasi", "Lokasi", "Ubicación", "Local", "Lieu", "Ort", "Posizione", "Konum", "Vị trí", "場所", "位置", "위치");
        d("Size", "Size", "Ukuran", "Saiz", "Tamaño", "Tamanho", "Taille", "Größe", "Dimensione", "Boyut", "Kích thước", "サイズ", "大小", "크기");
        d("Width", "Width", "Lebar", "Lebar", "Ancho", "Largura", "Largeur", "Breite", "Larghezza", "Genişlik", "Chiều rộng", "幅", "宽度", "너비");
        d("Corner Radius", "Corner Radius", "Sudut", "Penjuru", "Esquinas", "Cantos", "Arrondi", "Eckenradius", "Angoli", "Köşe", "Bo góc", "角丸", "圆角", "모서리");
        d("Save", "Save", "Simpan", "Simpan", "Guardar", "Salvar", "Enregistrer", "Sichern", "Salva", "Kaydet", "Lưu", "保存", "保存", "저장");
        d("Reset", "Reset", "Reset", "Set Semula", "Restablecer", "Redefinir", "Réinitialiser", "Zurücksetzen", "Ripristina", "Sıfırla", "Đặt lại", "リセット", "重置", "재설정");
    }

    public static String a(String str, Object... objArr) {
        return String.format(Locale.US, e(str), objArr);
    }

    public static Locale b() {
        String str = r7.b;
        if ("zh-TW".equals(str)) {
            return Locale.TRADITIONAL_CHINESE;
        }
        if ("zh".equals(str)) {
            return Locale.SIMPLIFIED_CHINESE;
        }
        if ("id".equals(str)) {
            return new Locale("id", "ID");
        }
        if ("ms".equals(str)) {
            return new Locale("ms", "MY");
        }
        if ("fil".equals(str)) {
            return new Locale("fil", "PH");
        }
        return (str == null || str.isEmpty()) ? Locale.ENGLISH : new Locale(str);
    }

    public static synchronized void c(Context context, String str) {
        if (context != null && str != null) {
            if (!str.isEmpty()) {
                HashSet hashSet = d;
                if (!hashSet.contains(str)) {
                    hashSet.add(str);
                    try {
                        InputStream inputStreamOpen = context.getAssets().open("i18n/gal_" + str + ".json");
                        try {
                            int iAvailable = inputStreamOpen.available();
                            byte[] bArr = new byte[iAvailable];
                            int i = 0;
                            while (i < iAvailable) {
                                int i2 = inputStreamOpen.read(bArr, i, iAvailable - i);
                                if (i2 <= 0) {
                                    break;
                                } else {
                                    i += i2;
                                }
                            }
                            JSONObject jSONObject = new JSONObject(new String(bArr, 0, i, StandardCharsets.UTF_8));
                            HashMap map = new HashMap();
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String strOptString = jSONObject.optString(next, null);
                                if (strOptString != null && !strOptString.isEmpty()) {
                                    map.put(next, strOptString);
                                }
                            }
                            if (!map.isEmpty()) {
                                c.put(str, map);
                            }
                            inputStreamOpen.close();
                        } catch (Throwable th) {
                            if (inputStreamOpen != null) {
                                try {
                                    inputStreamOpen.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public static void d(String str, String... strArr) {
        b.put(str, strArr);
    }

    public static String e(String str) {
        String str2;
        Context context;
        String str3 = r7.b;
        if (str3 != null && !d.contains(str3) && (context = r7.e) != null) {
            c(context, str3);
        }
        Map map = (Map) c.get(str3);
        if (map != null && (str2 = (String) map.get(str)) != null && !str2.isEmpty()) {
            return str2;
        }
        String[] strArr = (String[]) b.get(str);
        if (strArr == null) {
            return str;
        }
        String str4 = r7.b;
        if ("zh-TW".equals(str4)) {
            str4 = "zh";
        }
        int i = 0;
        while (true) {
            if (i >= 13) {
                i = 0;
                break;
            }
            if (a[i].equals(str4)) {
                break;
            }
            i++;
        }
        String str5 = i < strArr.length ? strArr[i] : null;
        return (str5 == null || str5.isEmpty()) ? strArr[0] : str5;
    }
}

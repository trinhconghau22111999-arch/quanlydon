package Com.hau.name

import android.widget.TextView

/** Hiện mã vừa quét lên ô chỉ đọc. Không còn gửi gì sang máy tính. */
class ScanOutputController(private val output: TextView) {

    init {
        output.alpha = 1f
        output.hint = "Quét mã để hiện ở đây"
    }

    /** Hiện mã vừa quét lên ô chỉ đọc. */
    fun show(content: String) {
        output.text = content
    }
}

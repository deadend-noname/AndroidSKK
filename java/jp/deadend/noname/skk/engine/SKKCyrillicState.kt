package jp.deadend.noname.skk.engine

import android.os.Build
import jp.deadend.noname.skk.R

// キリル文字モード
object SKKCyrillicState : SKKState {
    override val isTransient = false
    override val icon = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        R.drawable.ic_cyrillic
    } else {
        R.drawable.immodeic_cyrillic
    }
    private val mCyrillicMap = mapOf(
        'q' to "й", 'w' to "ц", 'e' to "у", 'r' to "к", 't' to "е", 'y' to "н", 'u' to "г", 'i' to "ш", 'o' to "щ", 'p' to "з", '-' to "х", '\\' to "ё",
        'Q' to "Й", 'W' to "Ц", 'E' to "У", 'R' to "К", 'T' to "Е", 'Y' to "Н", 'U' to "Г", 'I' to "Ш", 'O' to "Щ", 'P' to "З", '=' to "Х", '_' to "Ё",
        'a' to "ф", 's' to "ы", 'd' to "в", 'f' to "а", 'g' to "п", 'h' to "р", 'j' to "о", 'k' to "л", 'l' to "д", '/' to "ж", ':' to "ъ",
        'A' to "Ф", 'S' to "Ы", 'D' to "В", 'F' to "А", 'G' to "П", 'H' to "Р", 'J' to "О", 'K' to "Л", 'L' to "Д", '?' to "Ж", '*' to "Ъ",
        'z' to "я", 'x' to "ч", 'c' to "с", 'v' to "м", 'b' to "и", 'n' to "т", 'm' to "ь", ',' to "б", '.' to "ю", ']' to "э",
        'Z' to "Я", 'X' to "Ч", 'C' to "С", 'V' to "М", 'B' to "И", 'N' to "Т", 'M' to "Ь", '<' to "Б", '>' to "Ю", '}' to "Э"
    )
    const val KEYCODE_TOGGLE_CYRILLIC = -1012

    override fun handleKanaKey(context: SKKEngine) {
        context.changeState(SKKHiraganaState)
    }

    override fun processKey(context: SKKEngine, pcode: Int) {
        if (pcode == KEYCODE_TOGGLE_CYRILLIC) {
            context.changeState(SKKASCIIState)
            return
        }

        val cy = mCyrillicMap[pcode.toChar()]
        if (cy != null) {
            context.commitTextSKK(cy)
        } else {
            context.commitTextSKK(pcode.toChar().toString())
        }
    }

    override fun afterBackspace(context: SKKEngine) {}

    override fun handleCancel(context: SKKEngine) = false
}

class FlashcardsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flashcards)

        val flashcardText = findViewById<TextView>(R.id.flashcardText)
        val showAnswerButton = findViewById<Button>(R.id.showAnswerButton)

        showAnswerButton.setOnClickListener {
            flashcardText.text = "Rabbit" // це буде переклад картки
        }
    }
}

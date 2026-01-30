class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val welcomeText = findViewById<TextView>(R.id.welcomeText)
        val streakCounter = findViewById<TextView>(R.id.streakCounter)

        welcomeText.text = "Welcome back, Julia!"
        streakCounter.text = "50 day streak"

        findViewById<Button>(R.id.flashcardsButton).setOnClickListener {
            startActivity(Intent(this, FlashcardsActivity::class.java))
        }

        findViewById<Button>(R.id.videoButton).setOnClickListener {
            startActivity(Intent(this, VideoLessonsActivity::class.java))
        }

        findViewById<Button>(R.id.testsButton).setOnClickListener {
            startActivity(Intent(this, TestActivity::class.java))
        }
    }
}

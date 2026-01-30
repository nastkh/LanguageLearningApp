class VideoLessonsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video_lessons)

        val videoPlayer = findViewById<VideoView>(R.id.videoPlayer)
        val startQuizButton = findViewById<Button>(R.id.startQuizButton)

        // Встановлення відео
        val uri = Uri.parse("https://www.example.com/video.mp4")
        videoPlayer.setVideoURI(uri)
        videoPlayer.start()

        startQuizButton.setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
        }
    }
}

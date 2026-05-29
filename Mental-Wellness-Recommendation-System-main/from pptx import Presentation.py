from pptx import Presentation
from pptx.util import Inches, Pt
from pptx.enum.text import PP_ALIGN
from pptx.dml.color import RGBColor

# Create presentation
prs = Presentation()

# Slide 1: Title
slide_layout = prs.slide_layouts[0]  # Title slide
slide = prs.slides.add_slide(slide_layout)
title = slide.shapes.title
subtitle = slide.placeholders[1]
title.text = "System Architecture – Mental Health Recommendation App"
title.text_frame.paragraphs[0].font.size = Pt(40)
title.text_frame.paragraphs[0].font.color.rgb = RGBColor(214, 51, 108)  # #d6336c
subtitle.text = "A Web-Based Mental Health Assessment and Recommendation System"
subtitle.text_frame.paragraphs[0].font.size = Pt(24)

# Slide 2: User Layer
slide_layout = prs.slide_layouts[1]  # Title and content
slide = prs.slides.add_slide(slide_layout)
title = slide.shapes.title
title.text = "User Layer"
content = slide.placeholders[1].text_frame
content.text = "• Web browser interface\n• Interactive 7-question quiz\n• Views personalized recommendations"
content.paragraphs[0].font.size = Pt(20)

# Slide 3: Frontend Layer
slide = prs.slides.add_slide(slide_layout)
title = slide.shapes.title
title.text = "Frontend Layer"
content = slide.placeholders[1].text_frame
content.text = "• Technologies: HTML, CSS, JavaScript\n• Quiz UI (home.html)\n• Stores prediction in localStorage\n• Displays: Videos, Books, Journals, Games"

# Slide 4: Backend Layer
slide = prs.slides.add_slide(slide_layout)
title = slide.shapes.title
title.text = "Backend Layer (Flask)"
content = slide.placeholders[1].text_frame
content.text = "• Built with Flask Framework\n• Routes: /, /home, /submit, /recommendations\n• Runs ML Model (mental_health_model.pkl)\n• Processes answers & generates predictions"

# Slide 5: External Integrations
slide = prs.slides.add_slide(slide_layout)
title = slide.shapes.title
title.text = "External Integrations"
content = slide.placeholders[1].text_frame
content.text = "• YouTube Data API v3 → Mental health videos\n• Google Books API / Curated list → Book suggestions\n• PubMed / CrossRef APIs → Research journals\n• HTML5/Embedded Games → Relaxation activities"

# Slide 6: Data Flow
slide = prs.slides.add_slide(slide_layout)
title = slide.shapes.title
title.text = "Data Flow"
content = slide.placeholders[1].text_frame
content.text = "• User → Frontend → Flask Backend\n• Backend → ML Model → Predicted issue\n• Backend → APIs (YouTube, Books, Journals, Games)\n• Backend → Frontend → Personalized recommendations"

# Save presentation
prs.save("MentalHealthApp_Architecture.pptx")
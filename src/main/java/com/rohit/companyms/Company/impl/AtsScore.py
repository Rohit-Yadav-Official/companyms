import spacy
import sys

def calculate_similarity(resume_text, job_description_text):
    # Load the medium-sized model
    nlp = spacy.load("en_core_web_md")

    # Process the texts
    resume_doc = nlp(resume_text)
    job_doc = nlp(job_description_text)


    # Calculate similarity score
    similarity_score = resume_doc.similarity(job_doc)

    # Return the score
    return similarity_score

if __name__ == "__main__":
    # Ensure arguments are passed
    if len(sys.argv) < 3:
        print("Error: Please provide both resume text and job description text.")
        sys.exit(1)

    # Read the inputs
    resume_text = sys.argv[1]
    job_description_text = sys.argv[2]

    # Calculate and print similarity score
    score = calculate_similarity(resume_text, job_description_text)
    print(f"{score:.2f}")
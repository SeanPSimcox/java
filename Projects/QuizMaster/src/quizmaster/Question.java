package quizmaster;

/**
 * Represents a quiz question with multiple choices and a correct answer.
 * This class maintains the question text, answer choices, and the correct choice.
 * Each question has a question text, four answer choices, and a correct answer.
 *
 * @author Shashoom
 */
public class Question 
{
    private final String question, answer;
    private final String [] choices;

    /**
     * Creates a new instance of the 'Question' class.
     * 
     * @param question the text of the question
     * @param choices an array of answer choices
     * @param answer the correct answer
     */
    public Question(String question, String[] choices, String answer)
    {
        this.question = question;
        this.choices = choices;
        this.answer = answer;

    }

    /**
     * Retrieves the text of the question.
     * 
     * @return the question text
     */
    public String getQuestion() 
    {
        return question;
    }

    /**
     * Retrieves the correct answer.
     * 
     * @return the correct answer
     */
    public String getAnswer() 
    {
        return answer;
    }

    /**
     * Retrieves an array of answer choices.
     * 
     * @return an array of answer choices
     */
    public String[] getChoices() 
    {
        return choices;
    }
        
}

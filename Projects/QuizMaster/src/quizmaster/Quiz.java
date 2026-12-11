package quizmaster;

import java.util.ArrayList;

/**
 * Represents a quiz containing questions and answers.
 * This class manages the quiz questions, provides methods to add questions, 
 * generate random questions, and calculate the user's grade based on their
 * answers.
 * Each quiz consists of multiple questions.
 * 
 * @author Shashoom
 */
public class Quiz 
{
    private ArrayList<Question> questions = new ArrayList<Question>(0);
    
    /**
     * Adds a new question to the quiz.
     * 
     * @param questionTxt the text of the question
     * @param choices an array of answer choices
     * @param answer answer the correct answer
     */
    public void add(String questionTxt,String[] choices, String answer)
    {
        Question question = new Question(questionTxt,choices, answer);
        questions.add(question);
    }
    
    /**
     * Generates an array of random questions from the quiz.
     * 
     * @param size the number of random questions to generate
     * @return an array of random questions
     */
    public Question[] randomQuestions(int size)
    {
        Question[] randomQuestions = new Question[size];

        ArrayList<Question> source = new ArrayList<Question>();
        source.addAll(questions);
        
        for(int i = 0; i < randomQuestions.length; i++)
        {
            int sourceIndex = (int) Math.floor(Math.random() * source.size());
            randomQuestions[i] = source.get(sourceIndex);
            source.remove(sourceIndex);
        }
        return randomQuestions;
    }
    
    /**
     * Calculates the user's grade based on their answers.
     * 
     * @param questions an array of questions
     * @param answers the array of user answers
     * @return the user's grade as a percentage
     */
    public int grade(Question[] questions, String[] answers)
    {
        int correctans = 0;
        for(int i = 0; i < questions.length; i++)
        {
            String correctAns = questions[i].getAnswer();
            if(correctAns.equals(answers[i]))
                correctans++; 
        }
        return 100 * correctans / questions.length;
    }
}

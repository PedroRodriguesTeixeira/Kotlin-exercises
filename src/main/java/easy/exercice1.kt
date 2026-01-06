package easy

/***
 *
 *
 * Introduction
 *
 * Bob is a lackadaisical teenager. He likes to think that he's very cool. And he definitely doesn't get excited about things. That wouldn't be cool.
 *
 * When people talk to him, his responses are pretty limited.
 * Instructions
 *
 * Your task is to determine what Bob will reply to someone when they say something to him or ask him a question.
 *
 * Bob only ever answers one of five things:
 *
 *     "Sure." This is his response if you ask him a question, such as "How are you?" The convention used for questions is that it ends with a question mark.
 *     "Whoa, chill out!" This is his answer if you YELL AT HIM. The convention used for yelling is ALL CAPITAL LETTERS.
 *     "Calm down, I know what I'm doing!" This is what he says if you yell a question at him.
 *     "Fine. Be that way!" This is how he responds to silence. The convention used for silence is nothing, or various combinations of whitespace characters.
 *     "Whatever." This is what he answers to anything else.
 *
 *
 */

fun main(){

    callWithBob("How are you?")
    callWithBob("DUMP!")
    callWithBob("WHAT ARE YOU DOING?")
    callWithBob("")
    callWithBob("   ")
    callWithBob("You are a creazy guy.")

}

fun callWithBob(message: String){
    if (message.endsWith("?") && message == message.uppercase()){
        print("Bob: ")
        println("Calm down, I know what i'm doing!")
    } else if (message == message.uppercase() && message.isNotBlank()){
        print("Bob: ")
        println("Whoa, chill out.")
    } else if (message.endsWith("?")){
        print("Bob: ")
        println("Sure.")
    } else if(message.isBlank()){
        print("Bob: ")
        println("Fine. Be that way!")
    } else {
        println("Whatever.")
    }
}
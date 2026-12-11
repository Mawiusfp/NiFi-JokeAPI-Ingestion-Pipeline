import groovy.json.JsonSlurper
import groovy.json.JsonOutput
import org.apache.nifi.processor.io.StreamCallback

def flowFile = session.get()
if (!flowFile) return

try {
    flowFile = session.write(flowFile, { inputStream, outputStream ->

        def input = new JsonSlurper().parse(inputStream)

        if (input.joke) {
            input.normalised = input.joke
        } 
        else if (input.setup && input.delivery) {
            input.normalised = input.setup + " " + input.delivery
        } 
        else {
            throw new Exception("Unknown joke format")
        }

        outputStream.write(
            JsonOutput.toJson(input).getBytes("UTF-8")
        )

    } as StreamCallback)

    session.transfer(flowFile, REL_SUCCESS)

} catch (Exception e) {
    log.error("Joke normalisation failed: " + e.message, e)
    session.transfer(flowFile, REL_FAILURE)
}
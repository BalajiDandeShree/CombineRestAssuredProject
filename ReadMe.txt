java -Dhudson.model.DirectoryBrowserSupport.CSP="" -jar jenkins.war --httpPort=9090


mvn test "-DsuiteXmlFile=src/test/suite/testng.xml"

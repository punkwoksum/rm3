package hk.gov.gcis.rm.common.utils;

import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import java.util.Optional;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class SimpleXPathUtils {
    
    private static final XPath XPATH = XPathFactory.newInstance().newXPath();

    private SimpleXPathUtils() {}

    public static Optional<Node> selectSingleNode(Node contextNode, String xpathStr) throws XPathExpressionException {
        Node resultNode = (Node) XPATH.evaluate(xpathStr, contextNode, XPathConstants.NODE);
        return Optional.ofNullable(resultNode);
    }
    
    public static Optional<NodeList> selectNodeList(Node contextNode, String xpathStr) throws XPathExpressionException {
        NodeList resultNodeList = (NodeList) XPATH.evaluate(xpathStr, contextNode, XPathConstants.NODESET);
        return Optional.ofNullable(resultNodeList);
    }
}

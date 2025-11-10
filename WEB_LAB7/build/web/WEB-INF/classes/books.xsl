<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:output method="html"/>

    <!-- TODO customize transformation rules 
         syntax recommendation http://www.w3.org/TR/xslt 
    -->
    <xsl:template match="/">
        <html>
            <head>
                <title>books.xsl</title>
            </head>
            <body>
                <body>
                    <h2>List of Books</h2>
                    <table border="1">
                        <tr bgcolor="#9acd32">
                            <th>ISBN-10</th>
                            <th>TITLE</th>
                            <th>AUTHOR</th>
                            <th>PUBLISHER</th>
                            <th>DATE</th>
                            <th>PRICE</th>
                        </tr>
                        <xsl:for-each select="books/book">
                            <tr>
                                <td>
                                    <xsl:value-of select="isbn-10"/>
                                </td>
                                <td>
                                    <xsl:value-of select="title"/>
                                </td>
                                <td>
                                    <xsl:value-of select="author"/>
                                </td>
                                <td>
                                    <xsl:value-of select="publisher"/>
                                </td>
                                <td>
                                    <xsl:value-of select="publication-date"/>
                                </td>
                                <td>
                                    <xsl:value-of select="price"/>
                                </td>
                            </tr>
                        </xsl:for-each>
                    </table>
                </body>
            </body>
        </html>
    </xsl:template>

</xsl:stylesheet>

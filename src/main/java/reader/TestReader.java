package reader;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import model.TestResult;


//読み込み,変換用クラス
public class TestReader {
	public List<TestResult> testList = new ArrayList<>();

	// src/main/resources 配下のパス（クラスパスから読むので作業ディレクトリに依存しない）
	private static final String RESOURCE_PATH = "/sample_data/testresult_sample.json";
	private ObjectMapper mapper = new ObjectMapper();

	public void testReadJson() {
		try (InputStream in = TestReader.class.getResourceAsStream(RESOURCE_PATH)) {
		    if (in == null) {
			    throw new IllegalStateException("リソースが見つかりません: " + RESOURCE_PATH);
		    }
		    JsonNode contents = mapper.readTree(in);

		    for (JsonNode content: contents) {
			    TestResult testResult = mapper.treeToValue(content, TestResult.class);
			    testList.add(testResult);
		    }
		} catch (IOException e) {
		    // 読み込みに失敗したら処理を止める（空のまま先に進まないように）
		    throw new UncheckedIOException("JSONの読み込みに失敗しました: " + RESOURCE_PATH, e);
		}
	}
}

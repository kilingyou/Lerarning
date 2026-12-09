import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.StopWatch;

public class TestStopWatch {
    public static void main(String[] args) throws InterruptedException {
        StopWatch stopWatch = StopWatch.create();//获取StopWatch对象
        stopWatch.start();//开始计时，从0开始
        for(int i=0;i<10;i++)
        {
            System.out.println(String.valueOf(stopWatch.getTime()));//getTime获取的是毫秒值
            Thread.sleep(10);
        }
    }
}

package com.github.marschall.micrometer.jfr;

import io.micrometer.core.instrument.AbstractMeter;
import jdk.jfr.EventFactory;

abstract class AbstractJfrMeter<F extends AbstractMeterEventFactory<E>, E extends AbstractJfrMeterEvent> extends AbstractMeter {

  protected final F meterEventFactory;
  protected final EventFactory jfrEventFactory;
  
  AbstractJfrMeter(Id id, F meterEventFactory) {
    super(id);
    this.meterEventFactory = meterEventFactory;
    this.jfrEventFactory = this.meterEventFactory.newEventFactory();
  }

  E newEmptyEvent() {
    return this.meterEventFactory.newEmptyEvent(this.jfrEventFactory);
  }

  @Override
  public void close() {
    this.meterEventFactory.closeEventFactory(this.jfrEventFactory);
  }

  @Override
  public String toString() {
    return this.getClass().getSimpleName() + '(' + this.getId() + ')';
  }

}
